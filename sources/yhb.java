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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class yhb implements jb8 {
    public final /* synthetic */ qbb a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ hib d;

    public yhb(hib hibVar, qbb qbbVar, ArrayList arrayList, Context context) {
        this.d = hibVar;
        this.a = qbbVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        hib hibVar = this.d;
        if (hibVar.K == i && hibVar.J == j) {
            return;
        }
        hibVar.J = j;
        hibVar.K = i;
    }

    public final void b(boolean z) {
        hib hibVar = this.d;
        e eVar = hibVar.f;
        if (hibVar.b) {
            if (hibVar.c) {
                return;
            }
            if (z) {
                pl.W2(eVar.getParentActivity(), eVar.getClassGuid());
                return;
            } else {
                pl.X2(eVar.getParentActivity(), eVar.getClassGuid());
                return;
            }
        }
        WindowManager.LayoutParams layoutParams = hibVar.r;
        layoutParams.softInputMode = z ? 48 : 16;
        try {
            hibVar.n.updateViewLayout(hibVar.s, layoutParams);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, a40 a40Var) {
        long j2;
        gib gibVar;
        hib hibVar = this.d;
        ArrayList arrayList = hibVar.M0;
        if (hibVar.H0 || hibVar.V < 0.9f) {
            zd6 zd6Var = hibVar.E0;
            if (zd6Var != null) {
                zd6Var.e(0L, null);
            }
            yd6 yd6Var = hibVar.B0;
            if (yd6Var != null) {
                if (yd6Var.n) {
                    yd6Var.d();
                } else {
                    yd6Var.h();
                }
                hibVar.B0 = null;
            }
            ve4.b("StoryViewer requestPlayer ignored, because closed: " + hibVar.H0 + ", " + hibVar.V);
            a40Var.a = false;
            a40Var.c = null;
            a40Var.b = null;
            return;
        }
        Uri uri2 = hibVar.F0;
        boolean equals = TextUtils.equals(uri2 == null ? null : uri2.toString(), uri == null ? null : uri.toString());
        if (!equals || (gibVar = hibVar.A0) == null) {
            hibVar.F0 = uri;
            zd6 zd6Var2 = hibVar.E0;
            if (zd6Var2 != null) {
                zd6Var2.e(0L, null);
            }
            yd6 yd6Var2 = hibVar.B0;
            if (yd6Var2 != null) {
                if (yd6Var2.n) {
                    yd6Var2.d();
                } else {
                    yd6Var2.h();
                }
                hibVar.B0 = null;
            }
            gib gibVar2 = hibVar.A0;
            if (gibVar2 != null) {
                gibVar2.release(null);
                hibVar.A0 = null;
            }
            a40 a40Var2 = hibVar.G0;
            if (a40Var2 != null) {
                a40Var2.c = null;
                a40Var2.b = null;
                a40Var2.a = false;
                a40Var2.e = null;
                a40Var2.f = null;
                a40Var2.d = null;
                a40Var2.m();
                hibVar.G0 = null;
            }
            if (uri != null) {
                hibVar.G0 = a40Var;
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        break;
                    }
                    if (((gib) arrayList.get(i)).uri.equals(uri)) {
                        hibVar.A0 = (gib) arrayList.remove(i);
                        break;
                    }
                    i++;
                }
                gib gibVar3 = hibVar.A0;
                if (gibVar3 == null) {
                    gibVar3 = new gib(hibVar, hibVar.D0, hibVar.C0);
                    hibVar.A0 = gibVar3;
                    gibVar3.document = document;
                }
                gibVar3.uri = uri;
                gibVar3.setSpeed(hib.B1);
                a40 a40Var3 = hibVar.G0;
                gib gibVar4 = hibVar.A0;
                a40Var3.c = gibVar4;
                a40Var3.a = false;
                a40Var3.e = hibVar.z0;
                a40Var3.f = hibVar.C0;
                a40Var3.d = hibVar.D0;
                a40Var3.b = null;
                TLRPC.Document document2 = gibVar4.document;
                if (document2 != null) {
                    bg4.J.put(Long.valueOf(document2.id), 3);
                } else {
                    ConcurrentHashMap concurrentHashMap = bg4.I;
                }
                qe4.H(hibVar.h).i(3, hibVar.A0.document, null, null, null, null);
                if (j == 0) {
                    long j3 = hibVar.t1;
                    if (j3 != 0) {
                        hibVar.G0.a = true;
                        j2 = j3;
                        ve4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                        ((gib) hibVar.G0.c).start(false, hibVar.A(), uri, j2, hib.D1, hib.B1);
                        hibVar.G0.m();
                    }
                }
                j2 = j;
                ve4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                ((gib) hibVar.G0.c).start(false, hibVar.A(), uri, j2, hib.D1, hib.B1);
                hibVar.G0.m();
            } else {
                ve4.b("StoryViewer requestPlayer: url is null (1)");
            }
        } else if (equals) {
            hibVar.G0 = a40Var;
            a40Var.c = gibVar;
            a40Var.b = null;
            gibVar.setSpeed(hib.B1);
            a40 a40Var4 = hibVar.G0;
            a40Var4.a = hibVar.A0.firstFrameRendered;
            a40Var4.e = hibVar.z0;
            a40Var4.f = hibVar.C0;
            a40Var4.d = hibVar.D0;
            ve4.b("StoryViewer requestPlayer: same url");
        }
        i(false, uri != null);
        hibVar.t1 = 0L;
        hibVar.U();
    }

    public final void d(float f) {
        hib hibVar = this.d;
        if (hibVar.s0 != f) {
            hibVar.s0 = f;
            hibVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.m1 = false;
    }

    public final void f(boolean z) {
        gib gibVar;
        hib hibVar = this.d;
        if (!hibVar.f1 && z && hibVar.l0) {
            hibVar.l0 = false;
            a40 a40Var = hibVar.G0;
            if (a40Var != null && (gibVar = (gib) a40Var.c) != null) {
                gibVar.setSeeking(false);
            }
            ob8 x = hibVar.x();
            if (x != null) {
                x.invalidate();
            }
        }
        hibVar.f1 = z;
        hibVar.U();
    }

    public final void g(boolean z) {
        hib hibVar = this.d;
        hibVar.X0 = z;
        hibVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.t(dialog);
    }

    public final void i(boolean z, boolean z2) {
        hib hibVar = this.d;
        zd6 zd6Var = hibVar.E0;
        if (zd6Var != null) {
            zd6Var.setVisibility(z ? 0 : 8);
        }
        SurfaceView surfaceView = hibVar.D0;
        if (surfaceView != null) {
            surfaceView.setVisibility(z ? 8 : z2 ? 0 : 4);
        }
        zhb zhbVar = hibVar.C0;
        if (zhbVar != null) {
            zhbVar.setVisibility(z ? 8 : 0);
        }
    }

    public final void j() {
        hib hibVar = this.d;
        qbb qbbVar = this.a;
        if (qbbVar == null) {
            ArrayList arrayList = new ArrayList(this.b);
            int indexOf = arrayList.indexOf(Long.valueOf(hibVar.o0.getCurrentPeerView().getCurrentPeer()));
            if (indexOf < 0) {
                hibVar.o(false);
                return;
            }
            arrayList.remove(indexOf);
            if (hibVar.o0.E(true)) {
                hibVar.o0.H0 = new q49((Object) this, (Object) arrayList, indexOf, (byte) 22);
                return;
            } else {
                hibVar.o(false);
                return;
            }
        }
        if (hibVar.o0.y0 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(hibVar.o0.y0);
        int indexOf2 = hibVar.o0.getCurrentPeerView() == null ? -1 : arrayList2.indexOf(hibVar.o0.getCurrentPeerView().getCurrentDay());
        if (indexOf2 < 0) {
            hibVar.o(false);
            return;
        }
        arrayList2.remove(indexOf2);
        if (hibVar.o0.E(true)) {
            hibVar.o0.H0 = new jya((Object) this, (Object) qbbVar, (Object) arrayList2, (byte) 23);
        } else {
            hibVar.o(false);
        }
    }
}
