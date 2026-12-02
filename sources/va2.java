// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class va2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jb2 b;

    public /* synthetic */ va2(jb2 jb2Var, byte b) {
        this.a = b;
        this.b = jb2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final jb2 jb2Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    ol.d3(new wa2(jb2Var, (byte) 3));
                    break;
                }
                break;
            case 1:
                final byte b2 = 0;
                ol.d3(new Runnable() { // from class: ya2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        jb2 jb2Var2 = jb2Var;
                        byte b4 = 0;
                        switch (b3) {
                            case 0:
                                ArrayList arrayList = jb2Var2.g0;
                                jb2Var2.e0 = false;
                                if (tLObject2 != null && jb2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        jb2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject2;
                                    for (int i2 = 0; i2 < tL_messages_chats.chats.size(); i2++) {
                                        kb kbVar = new kb(jb2Var2.getParentActivity(), new za2(jb2Var2, b4), false, 0);
                                        TLRPC.Chat chat = tL_messages_chats.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != tL_messages_chats.chats.size() - 1) {
                                            z = false;
                                        }
                                        kbVar.a(chat, z);
                                        arrayList.add(kbVar);
                                        jb2Var2.y.addView(kbVar, tye.o(-1, 72));
                                    }
                                    jb2Var2.h0();
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    for (int i3 = 0; i3 < jb2Var2.Y.usernames.size(); i3++) {
                                        TLRPC.TL_username tL_username = jb2Var2.Y.usernames.get(i3);
                                        if (tL_username != null && tL_username.active && !tL_username.editable) {
                                            tL_username.active = false;
                                        }
                                    }
                                }
                                jb2Var2.t0 = false;
                                ol.d3(new wa2(jb2Var2, (byte) 4));
                                break;
                        }
                    }
                });
                break;
            case 2:
                final byte b3 = 1;
                ol.d3(new Runnable() { // from class: ya2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        jb2 jb2Var2 = jb2Var;
                        byte b4 = 0;
                        switch (b32) {
                            case 0:
                                ArrayList arrayList = jb2Var2.g0;
                                jb2Var2.e0 = false;
                                if (tLObject2 != null && jb2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        jb2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject2;
                                    for (int i2 = 0; i2 < tL_messages_chats.chats.size(); i2++) {
                                        kb kbVar = new kb(jb2Var2.getParentActivity(), new za2(jb2Var2, b4), false, 0);
                                        TLRPC.Chat chat = tL_messages_chats.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != tL_messages_chats.chats.size() - 1) {
                                            z = false;
                                        }
                                        kbVar.a(chat, z);
                                        arrayList.add(kbVar);
                                        jb2Var2.y.addView(kbVar, tye.o(-1, 72));
                                    }
                                    jb2Var2.h0();
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    for (int i3 = 0; i3 < jb2Var2.Y.usernames.size(); i3++) {
                                        TLRPC.TL_username tL_username = jb2Var2.Y.usernames.get(i3);
                                        if (tL_username != null && tL_username.active && !tL_username.editable) {
                                            tL_username.active = false;
                                        }
                                    }
                                }
                                jb2Var2.t0 = false;
                                ol.d3(new wa2(jb2Var2, (byte) 4));
                                break;
                        }
                    }
                });
                break;
            default:
                ol.d3(new fz1(jb2Var, tL_error, (byte) 25));
                break;
        }
    }
}
