// default package

import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.WindowManager;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class xhb implements ib8 {
    public final /* synthetic */ pbb a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ gib d;

    public xhb(gib gibVar, pbb pbbVar, ArrayList arrayList, Context context) {
        this.d = gibVar;
        this.a = pbbVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        gib gibVar = this.d;
        if (gibVar.K == i && gibVar.J == j) {
            return;
        }
        gibVar.J = j;
        gibVar.K = i;
    }

    public final void b(boolean z) {
        gib gibVar = this.d;
        e eVar = gibVar.f;
        if (gibVar.b) {
            if (gibVar.c) {
                return;
            }
            if (z) {
                ol.V2(eVar.getParentActivity(), eVar.getClassGuid());
                return;
            } else {
                ol.W2(eVar.getParentActivity(), eVar.getClassGuid());
                return;
            }
        }
        WindowManager.LayoutParams layoutParams = gibVar.r;
        layoutParams.softInputMode = z ? 48 : 16;
        try {
            gibVar.n.updateViewLayout(gibVar.s, layoutParams);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, z30 z30Var) {
        long j2;
        fib fibVar;
        gib gibVar = this.d;
        ArrayList arrayList = gibVar.M0;
        if (gibVar.H0 || gibVar.V < 0.9f) {
            xd6 xd6Var = gibVar.E0;
            if (xd6Var != null) {
                xd6Var.e(0L, null);
            }
            wd6 wd6Var = gibVar.B0;
            if (wd6Var != null) {
                if (wd6Var.n) {
                    wd6Var.d();
                } else {
                    wd6Var.h();
                }
                gibVar.B0 = null;
            }
            ue4.b("StoryViewer requestPlayer ignored, because closed: " + gibVar.H0 + ", " + gibVar.V);
            z30Var.a = false;
            z30Var.c = null;
            z30Var.b = null;
            return;
        }
        Uri uri2 = gibVar.F0;
        boolean equals = TextUtils.equals(uri2 == null ? null : uri2.toString(), uri == null ? null : uri.toString());
        if (!equals || (fibVar = gibVar.A0) == null) {
            gibVar.F0 = uri;
            xd6 xd6Var2 = gibVar.E0;
            if (xd6Var2 != null) {
                xd6Var2.e(0L, null);
            }
            wd6 wd6Var2 = gibVar.B0;
            if (wd6Var2 != null) {
                if (wd6Var2.n) {
                    wd6Var2.d();
                } else {
                    wd6Var2.h();
                }
                gibVar.B0 = null;
            }
            fib fibVar2 = gibVar.A0;
            if (fibVar2 != null) {
                fibVar2.release(null);
                gibVar.A0 = null;
            }
            z30 z30Var2 = gibVar.G0;
            if (z30Var2 != null) {
                z30Var2.c = null;
                z30Var2.b = null;
                z30Var2.a = false;
                z30Var2.e = null;
                z30Var2.f = null;
                z30Var2.d = null;
                z30Var2.m();
                gibVar.G0 = null;
            }
            if (uri != null) {
                gibVar.G0 = z30Var;
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        break;
                    }
                    if (((fib) arrayList.get(i)).uri.equals(uri)) {
                        gibVar.A0 = (fib) arrayList.remove(i);
                        break;
                    }
                    i++;
                }
                fib fibVar3 = gibVar.A0;
                if (fibVar3 == null) {
                    fibVar3 = new fib(gibVar, gibVar.D0, gibVar.C0);
                    gibVar.A0 = fibVar3;
                    fibVar3.document = document;
                }
                fibVar3.uri = uri;
                fibVar3.setSpeed(gib.B1);
                z30 z30Var3 = gibVar.G0;
                fib fibVar4 = gibVar.A0;
                z30Var3.c = fibVar4;
                z30Var3.a = false;
                z30Var3.e = gibVar.z0;
                z30Var3.f = gibVar.C0;
                z30Var3.d = gibVar.D0;
                z30Var3.b = null;
                TLRPC.Document document2 = fibVar4.document;
                if (document2 != null) {
                    zf4.J.put(Long.valueOf(document2.id), 3);
                } else {
                    ConcurrentHashMap concurrentHashMap = zf4.I;
                }
                pe4.H(gibVar.h).i(3, gibVar.A0.document, null, null, null, null);
                if (j == 0) {
                    long j3 = gibVar.t1;
                    if (j3 != 0) {
                        gibVar.G0.a = true;
                        j2 = j3;
                        ue4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                        ((fib) gibVar.G0.c).start(false, gibVar.A(), uri, j2, gib.D1, gib.B1);
                        gibVar.G0.m();
                    }
                }
                j2 = j;
                ue4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                ((fib) gibVar.G0.c).start(false, gibVar.A(), uri, j2, gib.D1, gib.B1);
                gibVar.G0.m();
            } else {
                ue4.b("StoryViewer requestPlayer: url is null (1)");
            }
        } else if (equals) {
            gibVar.G0 = z30Var;
            z30Var.c = fibVar;
            z30Var.b = null;
            fibVar.setSpeed(gib.B1);
            z30 z30Var4 = gibVar.G0;
            z30Var4.a = gibVar.A0.firstFrameRendered;
            z30Var4.e = gibVar.z0;
            z30Var4.f = gibVar.C0;
            z30Var4.d = gibVar.D0;
            ue4.b("StoryViewer requestPlayer: same url");
        }
        i(false, uri != null);
        gibVar.t1 = 0L;
        gibVar.U();
    }

    public final void d(float f) {
        gib gibVar = this.d;
        if (gibVar.s0 != f) {
            gibVar.s0 = f;
            gibVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.m1 = false;
    }

    public final void f(boolean z) {
        fib fibVar;
        gib gibVar = this.d;
        if (!gibVar.f1 && z && gibVar.l0) {
            gibVar.l0 = false;
            z30 z30Var = gibVar.G0;
            if (z30Var != null && (fibVar = (fib) z30Var.c) != null) {
                fibVar.setSeeking(false);
            }
            nb8 x = gibVar.x();
            if (x != null) {
                x.invalidate();
            }
        }
        gibVar.f1 = z;
        gibVar.U();
    }

    public final void g(boolean z) {
        gib gibVar = this.d;
        gibVar.X0 = z;
        gibVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.t(dialog);
    }

    public final void i(boolean z, boolean z2) {
        gib gibVar = this.d;
        xd6 xd6Var = gibVar.E0;
        if (xd6Var != null) {
            xd6Var.setVisibility(z ? 0 : 8);
        }
        SurfaceView surfaceView = gibVar.D0;
        if (surfaceView != null) {
            surfaceView.setVisibility(z ? 8 : z2 ? 0 : 4);
        }
        yhb yhbVar = gibVar.C0;
        if (yhbVar != null) {
            yhbVar.setVisibility(z ? 8 : 0);
        }
    }

    public final void j() {
        gib gibVar = this.d;
        pbb pbbVar = this.a;
        if (pbbVar == null) {
            ArrayList arrayList = new ArrayList(this.b);
            int indexOf = arrayList.indexOf(Long.valueOf(gibVar.o0.getCurrentPeerView().getCurrentPeer()));
            if (indexOf < 0) {
                gibVar.o(false);
                return;
            }
            arrayList.remove(indexOf);
            if (gibVar.o0.E(true)) {
                gibVar.o0.H0 = new p49((Object) this, (Object) arrayList, indexOf, (byte) 22);
                return;
            } else {
                gibVar.o(false);
                return;
            }
        }
        if (gibVar.o0.y0 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(gibVar.o0.y0);
        int indexOf2 = gibVar.o0.getCurrentPeerView() == null ? -1 : arrayList2.indexOf(gibVar.o0.getCurrentPeerView().getCurrentDay());
        if (indexOf2 < 0) {
            gibVar.o(false);
            return;
        }
        arrayList2.remove(indexOf2);
        if (gibVar.o0.E(true)) {
            gibVar.o0.H0 = new iya((Object) this, (Object) pbbVar, (Object) arrayList2, (byte) 23);
        } else {
            gibVar.o(false);
        }
    }
}
