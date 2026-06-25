
package chatApplication;

import java.util.ArrayList;

public class ChatController extends NameSetObserve{
    @Override
    public void setName(String name){
        for(ChatWindow chatWindow : chatWindowList){
            chatWindow.setSenderName(name);
        }
    }
    private ArrayList<ChatWindow>chatWindowList=new ArrayList<>();
    public void addChatWindow(ChatWindow chatWindow){
        chatWindowList.add(chatWindow);
    }
    public void removeChatWindow(ChatWindow chatWindow){
        chatWindowList.remove(chatWindow);
    }
    public void sendMessege(String name, String messege){
        for(ChatWindow chatWindow : chatWindowList){
            chatWindow.setMessege(name,messege);
        }
    }
}
