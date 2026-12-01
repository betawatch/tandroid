// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vm6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jn6 b;
    public final /* synthetic */ TLRPC.TL_chatInviteExported c;

    public /* synthetic */ vm6(jn6 jn6Var, TLRPC.TL_chatInviteExported tL_chatInviteExported, byte b) {
        this.a = b;
        this.b = jn6Var;
        this.c = tL_chatInviteExported;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final jn6 jn6Var = this.b;
                jn6Var.getClass();
                final byte b = 0;
                final TLRPC.TL_chatInviteExported tL_chatInviteExported = this.c;
                gl.d3(new Runnable() { // from class: wm6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        jn6 jn6Var2 = jn6Var;
                        switch (b2) {
                            case 0:
                                jn6Var2.getClass();
                                if (tL_error2 == null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject2;
                                    jn6Var2.e = tL_chatInviteExported3;
                                    TLRPC.ChatFull chatFull = jn6Var2.d;
                                    if (chatFull != null) {
                                        chatFull.exported_invite = tL_chatInviteExported3;
                                    }
                                    if (jn6Var2.getParentActivity() != null) {
                                        tL_chatInviteExported2.revoked = true;
                                        bn6 k0 = jn6Var2.k0();
                                        jn6Var2.k0.add(0, tL_chatInviteExported2);
                                        jn6Var2.m0(k0);
                                        et2.u(null, 2131748863, p31.b0(jn6Var2), R.raw.linkbroken, 36);
                                        break;
                                    }
                                }
                                break;
                            default:
                                ArrayList arrayList = jn6Var2.j0;
                                if (tL_error2 == null) {
                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInviteReplaced) {
                                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject2;
                                        if (!jn6Var2.p0) {
                                            jn6Var2.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        tL_chatInviteExported2.revoked = true;
                                        bn6 k02 = jn6Var2.k0();
                                        if (jn6Var2.p0 && jn6Var2.f == bgc.h(jn6Var2.getAccountInstance().a).e()) {
                                            arrayList.remove(tL_chatInviteExported2);
                                            arrayList.add(0, (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite);
                                        } else if (jn6Var2.e != null) {
                                            jn6Var2.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        jn6Var2.k0.add(0, tL_chatInviteExported2);
                                        jn6Var2.m0(k02);
                                    } else {
                                        jn6Var2.t0.b(tL_chatInviteExported2, tLObject2);
                                        TLRPC.ChatFull chatFull2 = jn6Var2.d;
                                        if (chatFull2 != null) {
                                            int i = chatFull2.invitesCount - 1;
                                            chatFull2.invitesCount = i;
                                            if (i < 0) {
                                                chatFull2.invitesCount = 0;
                                            }
                                            jn6Var2.getMessagesStorage().x1(jn6Var2.d.invitesCount, jn6Var2.n);
                                        }
                                    }
                                    if (jn6Var2.getParentActivity() != null) {
                                        et2.u(null, 2131748863, p31.b0(jn6Var2), R.raw.linkbroken, 36);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b2 = 1;
                final jn6 jn6Var2 = this.b;
                final TLRPC.TL_chatInviteExported tL_chatInviteExported2 = this.c;
                gl.d3(new Runnable() { // from class: wm6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        jn6 jn6Var22 = jn6Var2;
                        switch (b22) {
                            case 0:
                                jn6Var22.getClass();
                                if (tL_error2 == null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject2;
                                    jn6Var22.e = tL_chatInviteExported3;
                                    TLRPC.ChatFull chatFull = jn6Var22.d;
                                    if (chatFull != null) {
                                        chatFull.exported_invite = tL_chatInviteExported3;
                                    }
                                    if (jn6Var22.getParentActivity() != null) {
                                        tL_chatInviteExported22.revoked = true;
                                        bn6 k0 = jn6Var22.k0();
                                        jn6Var22.k0.add(0, tL_chatInviteExported22);
                                        jn6Var22.m0(k0);
                                        et2.u(null, 2131748863, p31.b0(jn6Var22), R.raw.linkbroken, 36);
                                        break;
                                    }
                                }
                                break;
                            default:
                                ArrayList arrayList = jn6Var22.j0;
                                if (tL_error2 == null) {
                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInviteReplaced) {
                                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject2;
                                        if (!jn6Var22.p0) {
                                            jn6Var22.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        tL_chatInviteExported22.revoked = true;
                                        bn6 k02 = jn6Var22.k0();
                                        if (jn6Var22.p0 && jn6Var22.f == bgc.h(jn6Var22.getAccountInstance().a).e()) {
                                            arrayList.remove(tL_chatInviteExported22);
                                            arrayList.add(0, (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite);
                                        } else if (jn6Var22.e != null) {
                                            jn6Var22.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        jn6Var22.k0.add(0, tL_chatInviteExported22);
                                        jn6Var22.m0(k02);
                                    } else {
                                        jn6Var22.t0.b(tL_chatInviteExported22, tLObject2);
                                        TLRPC.ChatFull chatFull2 = jn6Var22.d;
                                        if (chatFull2 != null) {
                                            int i = chatFull2.invitesCount - 1;
                                            chatFull2.invitesCount = i;
                                            if (i < 0) {
                                                chatFull2.invitesCount = 0;
                                            }
                                            jn6Var22.getMessagesStorage().x1(jn6Var22.d.invitesCount, jn6Var22.n);
                                        }
                                    }
                                    if (jn6Var22.getParentActivity() != null) {
                                        et2.u(null, 2131748863, p31.b0(jn6Var22), R.raw.linkbroken, 36);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                jn6 jn6Var3 = this.b;
                jn6Var3.getClass();
                gl.d3(new pk6((Object) jn6Var3, (Object) tL_error, (Object) this.c, (byte) 1));
                break;
        }
    }
}
