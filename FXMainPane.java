


import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

/**
 * This panel is the basic panel, inside which other panels are placed.  
 * Before beginning to implement, design the structure of your GUI in order to 
 * understand what panels go inside which ones, and what buttons or other components
 * go in which panels.  
 * @author ralexander
 *
 */
//make the main panel's layout be a VBox
public class FXMainPane extends VBox {

	//student Task #2:
	//  declare five buttons, a label, and a textfield
	//  declare two HBoxes
	private Button helloBtn, howdyBtn, chineseBtn, clearBtn, exitBtn;
	private Label feedbackLbl;
	private TextField feedbackTf;

	private HBox buttonHBox;
	private HBox feedbackHBox;
	
	//student Task #4:
	//  declare an instance of DataManager
	private DataManager dataMgr;
	/**
	 * The MainPanel constructor sets up the entire GUI in this approach.  Remember to
	 * wait to add a component to its containing component until the container has
	 * been created.  This is the only constraint on the order in which the following 
	 * statements appear.
	 */
	FXMainPane() {
		//student Task #2:
		//  instantiate the buttons, label, and textfield
		//  instantiate the HBoxes
		helloBtn = new Button("Hello");
        howdyBtn = new Button("Howdy");
        chineseBtn = new Button("Chinese");
        clearBtn = new Button("Clear");
        exitBtn = new Button("Exit");

        feedbackLbl = new Label("Feedback:");
        feedbackTf = new TextField();

        buttonHBox = new HBox();
        feedbackHBox = new HBox();
        
      
		//student Task #4:
		//  instantiate the DataManager instance
        dataMgr = new DataManager();

        ButtonHandler handler = new ButtonHandler();
        helloBtn.setOnAction(handler);
        howdyBtn.setOnAction(handler);
        chineseBtn.setOnAction(handler);
        clearBtn.setOnAction(handler);
        exitBtn.setOnAction(handler);
		//  set margins and set alignment of the components
     //to make it look cleaner on screan
        buttonHBox.setAlignment(Pos.CENTER);
        feedbackHBox.setAlignment(Pos.CENTER);

        buttonHBox.setSpacing(10);
        feedbackHBox.setSpacing(10);

        this.setAlignment(Pos.CENTER);
        this.setSpacing(15);
        this.setPadding(new Insets(20));
		//student Task #3:
		//  add the label and textfield to one of the HBoxes
		//  add the buttons to the other HBox
		//  add the HBoxes to this FXMainPanel (a VBox)
        feedbackHBox.getChildren().addAll(feedbackLbl, feedbackTf);
        buttonHBox.getChildren().addAll(helloBtn, howdyBtn, chineseBtn, clearBtn, exitBtn);
        this.getChildren().addAll(buttonHBox, feedbackHBox);
	}
	
	//Task #4:
	//  create a private inner class to handle the button clicks
	private class ButtonHandler implements EventHandler<ActionEvent> 
	{

	    @Override
	    public void handle(ActionEvent event) {

	        Object target = event.getSource();

	        if (target == helloBtn) {
	            feedbackTf.setText(dataMgr.getHello());
	        } else if (target == howdyBtn) {
	            feedbackTf.setText(dataMgr.getHowdy());
	        } else if (target == chineseBtn) {
	            feedbackTf.setText(dataMgr.getChinese());
	        } else if (target == clearBtn) {
	            feedbackTf.setText("");
	        } else if (target == exitBtn) {
	            Platform.exit();
	            System.exit(0);
	        }
	    }
	}
}
	
