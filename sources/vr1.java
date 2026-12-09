// default package

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class vr1 implements we9 {
    public final /* synthetic */ kw1 a;

    public vr1(kw1 kw1Var) {
        this.a = kw1Var;
    }

    @Override // we9
    public final void Q(View view, float f, float f2) {
        pa7 messageObject;
        boolean z;
        TLRPC.ChatFull chatFull;
        TLRPC.ChatFull chatFull2;
        kw1 kw1Var = this.a;
        if (kw1Var.getParentActivity() == null || kw1Var.z() || kw1Var.W7() || kw1Var.isInPreviewMode() || kw1Var.a8()) {
            return;
        }
        if (view instanceof vd2) {
            messageObject = ((vd2) view).getPrimaryMessageObject();
        } else {
            if (!(view instanceof pm1)) {
                return;
            }
            messageObject = ((pm1) view).getMessageObject();
            if (messageObject.l0) {
                return;
            }
        }
        pa7 pa7Var = messageObject;
        if ((pa7Var.k instanceof TLRPC.TL_message_secret) || !pa7Var.z() || pa7Var.h3() || pa7Var.D == 27) {
            return;
        }
        TLRPC.Chat chat = kw1Var.e;
        if (chat == null || we2.V(chat) || we2.w(26, kw1Var.e)) {
            xc9.b(false);
            String S = kw1Var.getMediaDataController().S();
            if (S.startsWith("animated_")) {
                z = kw1Var.l6 >= 0;
                if (!z && (chatFull2 = kw1Var.s8) != null) {
                    z = we2.w0(chatFull2, S);
                }
                if (z) {
                    kw1Var.wb(view, pa7Var, null, null, f, f2, bd9.b(S), true, false, false, false);
                    return;
                }
                return;
            }
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) kw1Var.getMediaDataController().r.get(S);
            if (tL_availableReaction == null || pa7Var.r4()) {
                return;
            }
            z = kw1Var.l6 >= 0;
            if (!z && (chatFull = kw1Var.s8) != null) {
                z = we2.w0(chatFull, tL_availableReaction.reaction);
            }
            if (z) {
                kw1Var.wb(view, pa7Var, null, null, f, f2, bd9.c(tL_availableReaction), true, false, false, false);
            }
        }
    }

    @Override // we9
    public final void c(float f, float f2, int i, View view) {
        boolean z;
        a aVar;
        vd2 vd2Var;
        pa7 messageObject;
        pa7 messageObject2;
        int i2;
        iwb iwbVar;
        kw1 kw1Var = this.a;
        z = ((e) kw1Var).inPreviewMode;
        if (z) {
            return;
        }
        kw1Var.R4 = true;
        boolean z2 = view instanceof pm1;
        if (z2 && (messageObject2 = ((pm1) view).getMessageObject()) != null) {
            TLRPC.MessageAction messageAction = messageObject2.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionWalletTonConnectRequest) {
                TLRPC.TL_messageActionWalletTonConnectRequest tL_messageActionWalletTonConnectRequest = (TLRPC.TL_messageActionWalletTonConnectRequest) messageAction;
                if (tL_messageActionWalletTonConnectRequest.expires <= kw1Var.getConnectionsManager().getCurrentTime() || messageObject2.O3() || pa7.B0(messageObject2.k) != 777000) {
                    return;
                }
                Activity parentActivity = kw1Var.getParentActivity();
                i2 = ((e) kw1Var).currentAccount;
                long j = tL_messageActionWalletTonConnectRequest.session_id;
                int f1 = messageObject2.f1();
                iwbVar = ((e) kw1Var).resourceProvider;
                ma5.q(parentActivity, i2, j, f1, iwbVar, null);
                return;
            }
        }
        boolean z3 = false;
        if (z2) {
            pm1 pm1Var = (pm1) view;
            if (pm1Var.getMessageObject().l0) {
                if (kw1Var.ob) {
                    return;
                }
                Bundle bundle = new Bundle();
                int i3 = pm1Var.getMessageObject().k.date;
                bundle.putLong("dialog_id", kw1Var.l6);
                bundle.putLong("topic_id", kw1Var.c());
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                v91 v91Var = new v91(0, i3, bundle);
                v91Var.O = kw1Var;
                kw1Var.presentFragment(v91Var);
                return;
            }
            if (pm1Var.getMessageObject() != null && (pm1Var.getMessageObject().k.action instanceof TLRPC.TL_messageActionBoostApply)) {
                kw1Var.getNotificationCenter().k(dv7.q3, Long.valueOf(kw1Var.l6));
                return;
            }
        }
        if (z2) {
            pm1 pm1Var2 = (pm1) view;
            if (pm1Var2.getMessageObject() != null && (pm1Var2.getMessageObject().k.action instanceof TLRPC.TL_messageActionSetSameChatWallPaper)) {
                bm.g3(new be(this, pm1Var2.getMessageObject().O1(), (byte) 16), 16L);
                return;
            }
        }
        aVar = ((e) kw1Var).actionBar;
        if (aVar.C() || kw1Var.b8()) {
            if (view instanceof vd2) {
                zu1 zu1Var = kw1Var.w9;
                vd2 vd2Var2 = (vd2) view;
                if (zu1Var.y(vd2Var2.getMessageObject())) {
                    return;
                } else {
                    z3 = !vd2Var2.C2(f);
                }
            }
            kw1Var.Ra(view, f, f2, z3);
            return;
        }
        if (!(view instanceof vd2) || (messageObject = (vd2Var = (vd2) view).getMessageObject()) == null || messageObject.D != 27) {
            kw1Var.Y5(view, true, false, f, f2, true, false, false);
            return;
        }
        messageObject.Z5();
        messageObject.M1 = true;
        vd2Var.I1();
        view.requestLayout();
        if (i >= 0) {
            kw1Var.D0.g(i);
        }
    }

    @Override // we9
    public final boolean p0(View view) {
        boolean z;
        pa7 messageObject;
        a aVar;
        TLRPC.ChatFull chatFull;
        kw1 kw1Var = this.a;
        if (!kw1Var.a8() && (!((z = view instanceof vd2)) || !((vd2) view).Q2())) {
            String S = kw1Var.getMediaDataController().S();
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) kw1Var.getMediaDataController().r.get(S);
            if (tL_availableReaction != null || (S != null && S.startsWith("animated_"))) {
                boolean z2 = kw1Var.l6 >= 0;
                if (!z2 && (chatFull = kw1Var.s8) != null) {
                    if (tL_availableReaction != null) {
                        S = tL_availableReaction.reaction;
                    }
                    z2 = we2.w0(chatFull, S);
                }
                if (z2) {
                    if (z) {
                        messageObject = ((vd2) view).getPrimaryMessageObject();
                    } else if (view instanceof pm1) {
                        messageObject = ((pm1) view).getMessageObject();
                    }
                    if (messageObject != null && !messageObject.l0 && !messageObject.o4() && messageObject.z() && !messageObject.Z2()) {
                        aVar = ((e) kw1Var).actionBar;
                        if (!aVar.C() && !kw1Var.z() && !kw1Var.W7() && !messageObject.r4()) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
