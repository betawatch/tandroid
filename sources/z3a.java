// default package

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z3a implements ye9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ z3a(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override // ye9
    public final void f(int i, View view) {
        id9 id9Var;
        TLRPC.Document document;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                e4a e4aVar = (e4a) frameLayout;
                e eVar = e4aVar.K;
                vc vcVar = e4aVar.c;
                xa7 E = vcVar.E(i);
                if (E != null) {
                    if (!e4aVar.M.q()) {
                        if (view instanceof b4a) {
                            hna hnaVar = ((b4a) view).a;
                            xa7 message = hnaVar.getMessage();
                            TLRPC.Document I0 = message.I0();
                            if (hnaVar.K) {
                                if (message.t4() || xa7.e5(message.k)) {
                                    MediaController.x().Q(message);
                                    break;
                                } else {
                                    boolean x = message.x();
                                    if (!x) {
                                        TLRPC.Message message2 = message.k;
                                        boolean z = message2 != null && message2.noforwards;
                                        tub O0 = E.k.peer_id.channel_id != 0 ? gj7.w1(b6f.w0).O0(Long.valueOf(E.k.peer_id.channel_id)) : null;
                                        if (O0 == null) {
                                            O0 = E.k.peer_id.chat_id != 0 ? gj7.w1(b6f.w0).O0(Long.valueOf(E.k.peer_id.chat_id)) : null;
                                        }
                                        if (O0 != null) {
                                            z = O0.noforwards;
                                        }
                                        x = x || z;
                                    }
                                    if (x) {
                                        PhotoViewer.s0().U1(null, eVar, null);
                                        ArrayList arrayList = new ArrayList();
                                        arrayList.add(message);
                                        PhotoViewer.s0().U1(null, eVar, null);
                                        PhotoViewer.s0().o1(arrayList, 0, 0L, 0L, 0L, new hl8());
                                        break;
                                    } else {
                                        nm.u2(message, e4aVar.J, eVar);
                                    }
                                }
                            } else if (hnaVar.J) {
                                og4.I(j5.a(b6f.w0).a).g(I0);
                                hnaVar.f(true);
                            } else {
                                E.P = true;
                                og4.I(j5.a(b6f.w0).a).a0(I0, E, 0, 0);
                                hnaVar.f(true);
                                au3.q(i2).y();
                            }
                            e4aVar.d(true);
                        }
                        if (view instanceof dna) {
                            ((dna) view).a();
                            break;
                        }
                    } else {
                        e4aVar.M.i(E, view, 0);
                        nl4 nl4Var = e4aVar.N;
                        int j1 = E.j1();
                        nl4Var.a = xa7.E0(E.k);
                        nl4Var.b = j1;
                        vcVar.g(i);
                        if (!e4aVar.M.q()) {
                            vcVar.m(0, ((e4a) vcVar.d).r);
                            break;
                        }
                    }
                }
                break;
            default:
                v9a v9aVar = (v9a) frameLayout;
                try {
                    if (!(view instanceof f9a)) {
                        if (!(view instanceof ImageView)) {
                            if (!(view instanceof a9a)) {
                                if (view != null) {
                                    view.callOnClick();
                                    break;
                                }
                            } else {
                                v9aVar.g(i, (a9a) view);
                                if (i2 != 1 && i2 != 11) {
                                    v9aVar.performHapticFeedback(3, 1);
                                }
                            }
                        } else {
                            v9aVar.m(view, null);
                            if (i2 != 1 && i2 != 11) {
                                v9aVar.performHapticFeedback(3, 1);
                            }
                        }
                    } else {
                        f9a f9aVar = (f9a) view;
                        if (f9aVar.r || (((id9Var = f9aVar.x) != null && id9Var.a) || i2 == 13 || i2 == 14)) {
                            v9aVar.j();
                            v9aVar.p(f9aVar, f9aVar.x);
                        } else if (!f9aVar.S || (document = f9aVar.d) == null) {
                            v9aVar.m(f9aVar, f9aVar.e);
                        } else if (v9aVar.d0 == 6) {
                            v9aVar.n(f9aVar, Long.valueOf(document.id), document, f9aVar.s, null);
                        } else {
                            v9aVar.n(f9aVar, null, document, f9aVar.s, null);
                        }
                        if (i2 != 1 && i2 != 11) {
                            v9aVar.performHapticFeedback(3, 1);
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
