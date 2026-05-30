package com.tecnoweb.grupo21sa.interfaces;

import com.tecnoweb.grupo21sa.utils.Email;
import java.util.List;

public interface IEmailEventListener {
    void onReceiveEmailEvent(List<Email> emails);
}
