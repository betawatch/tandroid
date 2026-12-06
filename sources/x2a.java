// default package

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class x2a implements qd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ x2a(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override // qd9
    public final void d(int i, View view) {
        wb9 wb9Var;
        TLRPC.Document document;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                c3a c3aVar = (c3a) frameLayout;
                e eVar = c3aVar.H;
                ry0 ry0Var = c3aVar.c;
                k97 E = ry0Var.E(i);
                if (E != null) {
                    if (!c3aVar.J.v()) {
                        if (view instanceof z2a) {
                            hma hmaVar = ((z2a) view).a;
                            k97 message = hmaVar.getMessage();
                            TLRPC.Document F0 = message.F0();
                            if (hmaVar.H) {
                                if (message.h4() || k97.R4(message.k)) {
                                    MediaController.z().V(message);
                                    break;
                                } else {
                                    boolean x = message.x();
                                    if (!x) {
                                        TLRPC.Message message2 = message.k;
                                        boolean z = message2 != null && message2.noforwards;
                                        TLRPC.Chat M0 = E.k.peer_id.channel_id != 0 ? qh7.s1(uic.t0).M0(Long.valueOf(E.k.peer_id.channel_id)) : null;
                                        if (M0 == null) {
                                            M0 = E.k.peer_id.chat_id != 0 ? qh7.s1(uic.t0).M0(Long.valueOf(E.k.peer_id.chat_id)) : null;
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
                                        PhotoViewer.r0().n1(arrayList, 0, 0L, 0L, 0L, new qj8());
                                        break;
                                    } else {
                                        ul.s2(message, c3aVar.G, eVar);
                                    }
                                }
                            } else if (hmaVar.G) {
                                df4.H(k5.a(uic.t0).a).g(F0);
                                hmaVar.f(true);
                            } else {
                                E.P = true;
                                df4.H(k5.a(uic.t0).a).Z(F0, E, 0, 0);
                                hmaVar.f(true);
                                ss3.q(i2).y();
                            }
                            c3aVar.d(true);
                        }
                        if (view instanceof cma) {
                            ((cma) view).a();
                            break;
                        }
                    } else {
                        c3aVar.J.o(E, view, 0);
                        yj4 yj4Var = c3aVar.K;
                        int f1 = E.f1();
                        yj4Var.a = k97.B0(E.k);
                        yj4Var.b = f1;
                        ry0Var.g(i);
                        if (!c3aVar.J.v()) {
                            ry0Var.m(0, ((c3a) ry0Var.d).r);
                            break;
                        }
                    }
                }
                break;
            default:
                r8a r8aVar = (r8a) frameLayout;
                try {
                    if (!(view instanceof a8a)) {
                        if (!(view instanceof ImageView)) {
                            if (!(view instanceof v7a)) {
                                if (view != null) {
                                    view.callOnClick();
                                    break;
                                }
                            } else {
                                r8aVar.h(i, (v7a) view);
                                if (i2 != 1 && i2 != 11) {
                                    r8aVar.performHapticFeedback(3, 1);
                                }
                            }
                        } else {
                            r8aVar.n(view, null);
                            if (i2 != 1 && i2 != 11) {
                                r8aVar.performHapticFeedback(3, 1);
                            }
                        }
                    } else {
                        a8a a8aVar = (a8a) view;
                        if (a8aVar.s || (((wb9Var = a8aVar.y) != null && wb9Var.a) || i2 == 13 || i2 == 14)) {
                            r8aVar.k();
                            r8aVar.q(a8aVar, a8aVar.y);
                        } else if (!a8aVar.R || (document = a8aVar.d) == null) {
                            r8aVar.n(a8aVar, a8aVar.e);
                        } else if (r8aVar.a0 == 6) {
                            r8aVar.o(a8aVar, Long.valueOf(document.id), document, a8aVar.w, null);
                        } else {
                            r8aVar.o(a8aVar, null, document, a8aVar.w, null);
                        }
                        if (i2 != 1 && i2 != 11) {
                            r8aVar.performHapticFeedback(3, 1);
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
