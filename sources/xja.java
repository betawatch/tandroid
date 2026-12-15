// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xja implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ SessionsActivity b;

    public /* synthetic */ xja(SessionsActivity sessionsActivity, byte b) {
        this.a = b;
        this.b = sessionsActivity;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 4;
        final byte b3 = 0;
        final SessionsActivity sessionsActivity = this.b;
        switch (b) {
            case 0:
                bm.f3(new bfa(sessionsActivity, b2));
                break;
            case 1:
                final byte b4 = 1;
                bm.f3(new Runnable() { // from class: zja
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        SessionsActivity sessionsActivity2 = sessionsActivity;
                        switch (b5) {
                            case 0:
                                if (sessionsActivity2.getParentActivity() != null) {
                                    if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                        zu2.u(null, 2131754270, m41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    } else {
                                        zu2.u(null, 2131743437, m41.b0(sessionsActivity2), R.raw.error, 36);
                                    }
                                    sessionsActivity2.q0(false);
                                    break;
                                }
                                break;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    zu2.u(null, 2131754275, m41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.q0(false);
                                    break;
                                }
                                break;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    zu2.u(null, 2131754275, m41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.q0(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                for (int i = 0; i < 4; i++) {
                    ilc h = ilc.h(i);
                    if (h.o()) {
                        h.d = false;
                        h.u(false);
                        oj7.s1(i).l4(joa.e, joa.f);
                        ConnectionsManager.getInstance(i).setUserId(h.e());
                    }
                }
                break;
            case 2:
                final byte b5 = 2;
                bm.f3(new Runnable() { // from class: zja
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b52 = b5;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        SessionsActivity sessionsActivity2 = sessionsActivity;
                        switch (b52) {
                            case 0:
                                if (sessionsActivity2.getParentActivity() != null) {
                                    if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                        zu2.u(null, 2131754270, m41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    } else {
                                        zu2.u(null, 2131743437, m41.b0(sessionsActivity2), R.raw.error, 36);
                                    }
                                    sessionsActivity2.q0(false);
                                    break;
                                }
                                break;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    zu2.u(null, 2131754275, m41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.q0(false);
                                    break;
                                }
                                break;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    zu2.u(null, 2131754275, m41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.q0(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                for (int i2 = 0; i2 < 4; i2++) {
                    ilc h2 = ilc.h(i2);
                    if (h2.o()) {
                        h2.d = false;
                        h2.u(false);
                        oj7.s1(i2).l4(joa.e, joa.f);
                        ConnectionsManager.getInstance(i2).setUserId(h2.e());
                    }
                }
                break;
            default:
                bm.f3(new Runnable() { // from class: zja
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b52 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        SessionsActivity sessionsActivity2 = sessionsActivity;
                        switch (b52) {
                            case 0:
                                if (sessionsActivity2.getParentActivity() != null) {
                                    if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                        zu2.u(null, 2131754270, m41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    } else {
                                        zu2.u(null, 2131743437, m41.b0(sessionsActivity2), R.raw.error, 36);
                                    }
                                    sessionsActivity2.q0(false);
                                    break;
                                }
                                break;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    zu2.u(null, 2131754275, m41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.q0(false);
                                    break;
                                }
                                break;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    zu2.u(null, 2131754275, m41.b0(sessionsActivity2), R.raw.contact_check, 36);
                                    sessionsActivity2.q0(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
        }
    }
}
