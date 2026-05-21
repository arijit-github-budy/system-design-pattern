package Command;

// Command interface
interface ICommand {
    void excecute();

    void undo();
}

// Receivers
class Light {
    public void on() {
        System.out.println("Light is ON");
    }

    public void off() {
        System.out.println("Light is OFF");
    }
}

class Fan {
    public void on() {
        System.out.println("Fan is ON");
    }

    public void off() {
        System.out.println("Fan is OFF");
    }
}

// Concrete Command for Light
class LightCommand implements ICommand {
    private Light light;

    public LightCommand(Light light) {
        this.light = light;
    }

    public void excecute() {
        light.on();
    }

    public void undo() {
        light.off();
    }
}

// Concrete Command for Fan
class FanCommand implements ICommand {
    private Fan fan;

    public FanCommand(Fan fan) {
        this.fan = fan;
    }

    public void excecute() {
        fan.on();
    }

    public void undo() {
        fan.off();
    }
}

// Invoker: Remote Controller with static array of 4 buttons
class RemoteController {
    private static final int numButtons = 4;
    private ICommand[] buttons;
    private boolean[] buttonPressed;

    public RemoteController() {
        buttons = new ICommand[numButtons];
        buttonPressed = new boolean[numButtons];

        for (int i = 0; i < numButtons; i++) {
            buttons[i] = null;
            buttonPressed[i] = false;
        }
    }

    public void setCommand(int idx, ICommand cmd) {
        if (idx >= 0 && idx < numButtons) {
            buttons[idx] = cmd;
        }
    }

    public void pressButton(int idx) {
        if (idx >= 0 && idx < numButtons && buttons[idx] != null) {
            if (!buttonPressed[idx]) {
                buttons[idx].excecute();
            } else {
                buttons[idx].undo();
            }

            buttonPressed[idx] = !buttonPressed[idx];
        } else {
            System.out.println("No command assigned at button " + idx);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Light light = new Light();
        Fan fan = new Fan();

        RemoteController remoteController = new RemoteController();

        remoteController.setCommand(0, new LightCommand(light));
        remoteController.setCommand(1, new FanCommand(fan));

        // Simulate button presses (toggle behavior)
        System.out.println("--- Toggling Light Button 0 ---");
        remoteController.pressButton(0);
        remoteController.pressButton(0);

        System.out.println("--- Toggling Fan Button 1 ---");
        remoteController.pressButton(1); // ON
        remoteController.pressButton(1); // OFF

        // Press unassigned button to show default message
        System.out.println("--- Pressing Unassigned Button 2 ---");
        remoteController.pressButton(2);
    }
}
