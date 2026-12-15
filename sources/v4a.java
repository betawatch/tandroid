// default package

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v4a implements uf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ v4a(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override // uf9
    public final void c(int i, View view) {
        ae9 ae9Var;
        TLRPC.Document document;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                a5a a5aVar = (a5a) frameLayout;
                e eVar = a5aVar.H;
                wy0 wy0Var = a5aVar.c;
                db7 E = wy0Var.E(i);
                if (E != null) {
                    if (!a5aVar.J.u()) {
                        if (view instanceof x4a) {
                            loa loaVar = ((x4a) view).a;
                            db7 message = loaVar.getMessage();
                            TLRPC.Document F0 = message.F0();
                            if (loaVar.H) {
                                if (message.i4() || db7.T4(message.k)) {
                                    MediaController.y().Q(message);
                                    break;
                                } else {
                                    boolean x = message.x();
                                    if (!x) {
                                        TLRPC.Message message2 = message.k;
                                        boolean z = message2 != null && message2.noforwards;
                                        TLRPC.Chat M0 = E.k.peer_id.channel_id != 0 ? oj7.s1(ilc.t0).M0(Long.valueOf(E.k.peer_id.channel_id)) : null;
                                        if (M0 == null) {
                                            M0 = E.k.peer_id.chat_id != 0 ? oj7.s1(ilc.t0).M0(Long.valueOf(E.k.peer_id.chat_id)) : null;
                                        }
                                        if (M0 != null) {
                                            z = M0.noforwards;
                                        }
                                        x = x || z;
                                    }
                                    if (x) {
                                        PhotoViewer.r0().T1(null, eVar, null);
                                        ArrayList arrayList = new ArrayList();
                                        arrayList.add(message);
                                        PhotoViewer.r0().T1(null, eVar, null);
                                        PhotoViewer.r0().n1(arrayList, 0, 0L, 0L, 0L, new ul8());
                                        break;
                                    } else {
                                        bm.t2(message, a5aVar.G, eVar);
                                    }
                                }
                            } else if (loaVar.G) {
                                xf4.H(k5.a(ilc.t0).a).g(F0);
                                loaVar.f(true);
                            } else {
                                E.P = true;
                                xf4.H(k5.a(ilc.t0).a).Z(F0, E, 0, 0);
                                loaVar.f(true);
                                lt3.q(i2).y();
                            }
                            a5aVar.d(true);
                        }
                        if (view instanceof hoa) {
                            ((hoa) view).a();
                            break;
                        }
                    } else {
                        a5aVar.J.i(E, view, 0);
                        rk4 rk4Var = a5aVar.K;
                        int f1 = E.f1();
                        rk4Var.a = db7.B0(E.k);
                        rk4Var.b = f1;
                        wy0Var.g(i);
                        if (!a5aVar.J.u()) {
                            wy0Var.m(0, ((a5a) wy0Var.d).r);
                            break;
                        }
                    }
                }
                break;
            default:
                paa paaVar = (paa) frameLayout;
                try {
                    if (!(view instanceof x9a)) {
                        if (!(view instanceof ImageView)) {
                            if (!(view instanceof s9a)) {
                                if (view != null) {
                                    view.callOnClick();
                                    break;
                                }
                            } else {
                                paaVar.h(i, (s9a) view);
                                if (i2 != 1 && i2 != 11) {
                                    paaVar.performHapticFeedback(3, 1);
                                }
                            }
                        } else {
                            paaVar.n(view, null);
                            if (i2 != 1 && i2 != 11) {
                                paaVar.performHapticFeedback(3, 1);
                            }
                        }
                    } else {
                        x9a x9aVar = (x9a) view;
                        if (x9aVar.s || (((ae9Var = x9aVar.y) != null && ae9Var.a) || i2 == 13 || i2 == 14)) {
                            paaVar.k();
                            paaVar.q(x9aVar, x9aVar.y);
                        } else if (!x9aVar.R || (document = x9aVar.d) == null) {
                            paaVar.n(x9aVar, x9aVar.e);
                        } else if (paaVar.a0 == 6) {
                            paaVar.o(x9aVar, Long.valueOf(document.id), document, x9aVar.w, null);
                        } else {
                            paaVar.o(x9aVar, null, document, x9aVar.w, null);
                        }
                        if (i2 != 1 && i2 != 11) {
                            paaVar.performHapticFeedback(3, 1);
                        }
                    }
                    break;
                } catch (Exception unused) {
                    return;
                }
                break;
        }
    }
}
