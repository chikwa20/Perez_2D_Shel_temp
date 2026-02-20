/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package config;

/**
 *
 * @author 63967
 */
public class session {
    
    private static session instance;
    private int a_id;
    private String email;
    private String name;
    private String type;
    private String status;
    
    

    private session() {
        // Private constructor to prevent instantiation
    }

    public static synchronized session getInstance() {
        if (instance == null) {
            instance = new session();
        }
        return instance;
    }
    
    public static boolean isInstanceEmpty() {
        return instance == null;
    }

   public int getId() {
        return a_id;
    }

    public void setId(int a_id) {
        this.a_id = a_id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    
 
}
