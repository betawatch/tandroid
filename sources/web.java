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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class web implements tb8 {
    public final /* synthetic */ l8b a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ efb d;

    public web(efb efbVar, l8b l8bVar, ArrayList arrayList, Context context) {
        this.d = efbVar;
        this.a = l8bVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        efb efbVar = this.d;
        if (efbVar.N == i && efbVar.M == j) {
            return;
        }
        efbVar.M = j;
        efbVar.N = i;
    }

    public final void b(boolean z) {
        efb efbVar = this.d;
        e eVar = efbVar.f;
        if (efbVar.b) {
            if (efbVar.c) {
                return;
            }
            if (z) {
                pm.Z2(eVar.getParentActivity(), eVar.getClassGuid());
                return;
            } else {
                pm.a3(eVar.getParentActivity(), eVar.getClassGuid());
                return;
            }
        }
        WindowManager.LayoutParams layoutParams = efbVar.r;
        layoutParams.softInputMode = z ? 48 : 16;
        try {
            efbVar.n.updateViewLayout(efbVar.s, layoutParams);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, y40 y40Var) {
        long j2;
        dfb dfbVar;
        efb efbVar = this.d;
        ArrayList arrayList = efbVar.P0;
        if (efbVar.K0 || efbVar.Y < 0.9f) {
            jd6 jd6Var = efbVar.H0;
            if (jd6Var != null) {
                jd6Var.e(0L, null);
            }
            id6 id6Var = efbVar.E0;
            if (id6Var != null) {
                if (id6Var.n) {
                    id6Var.d();
                } else {
                    id6Var.h();
                }
                efbVar.E0 = null;
            }
            qe4.b("StoryViewer requestPlayer ignored, because closed: " + efbVar.K0 + ", " + efbVar.Y);
            y40Var.a = false;
            y40Var.c = null;
            y40Var.b = null;
            return;
        }
        Uri uri2 = efbVar.I0;
        boolean equals = TextUtils.equals(uri2 == null ? null : uri2.toString(), uri == null ? null : uri.toString());
        if (!equals || (dfbVar = efbVar.D0) == null) {
            efbVar.I0 = uri;
            jd6 jd6Var2 = efbVar.H0;
            if (jd6Var2 != null) {
                jd6Var2.e(0L, null);
            }
            id6 id6Var2 = efbVar.E0;
            if (id6Var2 != null) {
                if (id6Var2.n) {
                    id6Var2.d();
                } else {
                    id6Var2.h();
                }
                efbVar.E0 = null;
            }
            dfb dfbVar2 = efbVar.D0;
            if (dfbVar2 != null) {
                dfbVar2.release(null);
                efbVar.D0 = null;
            }
            y40 y40Var2 = efbVar.J0;
            if (y40Var2 != null) {
                y40Var2.c = null;
                y40Var2.b = null;
                y40Var2.a = false;
                y40Var2.e = null;
                y40Var2.f = null;
                y40Var2.d = null;
                y40Var2.m();
                efbVar.J0 = null;
            }
            if (uri != null) {
                efbVar.J0 = y40Var;
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        break;
                    }
                    if (((dfb) arrayList.get(i)).uri.equals(uri)) {
                        efbVar.D0 = (dfb) arrayList.remove(i);
                        break;
                    }
                    i++;
                }
                dfb dfbVar3 = efbVar.D0;
                if (dfbVar3 == null) {
                    dfbVar3 = new dfb(efbVar, efbVar.G0, efbVar.F0);
                    efbVar.D0 = dfbVar3;
                    dfbVar3.document = document;
                }
                dfbVar3.uri = uri;
                dfbVar3.setSpeed(efb.E1);
                y40 y40Var3 = efbVar.J0;
                dfb dfbVar4 = efbVar.D0;
                y40Var3.c = dfbVar4;
                y40Var3.a = false;
                y40Var3.e = efbVar.C0;
                y40Var3.f = efbVar.F0;
                y40Var3.d = efbVar.G0;
                y40Var3.b = null;
                TLRPC.Document document2 = dfbVar4.document;
                if (document2 != null) {
                    yf4.M.put(Long.valueOf(document2.id), 3);
                } else {
                    ConcurrentHashMap concurrentHashMap = yf4.L;
                }
                le4.I(efbVar.h).i(3, efbVar.D0.document, null, null, null, null);
                if (j == 0) {
                    long j3 = efbVar.w1;
                    if (j3 != 0) {
                        efbVar.J0.a = true;
                        j2 = j3;
                        qe4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                        ((dfb) efbVar.J0.c).start(false, efbVar.A(), uri, j2, efb.G1, efb.E1);
                        efbVar.J0.m();
                    }
                }
                j2 = j;
                qe4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                ((dfb) efbVar.J0.c).start(false, efbVar.A(), uri, j2, efb.G1, efb.E1);
                efbVar.J0.m();
            } else {
                qe4.b("StoryViewer requestPlayer: url is null (1)");
            }
        } else if (equals) {
            efbVar.J0 = y40Var;
            y40Var.c = dfbVar;
            y40Var.b = null;
            dfbVar.setSpeed(efb.E1);
            y40 y40Var4 = efbVar.J0;
            y40Var4.a = efbVar.D0.firstFrameRendered;
            y40Var4.e = efbVar.C0;
            y40Var4.f = efbVar.F0;
            y40Var4.d = efbVar.G0;
            qe4.b("StoryViewer requestPlayer: same url");
        }
        i(false, uri != null);
        efbVar.w1 = 0L;
        efbVar.U();
    }

    public final void d(float f) {
        efb efbVar = this.d;
        if (efbVar.v0 != f) {
            efbVar.v0 = f;
            efbVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.p1 = false;
    }

    public final void f(boolean z) {
        dfb dfbVar;
        efb efbVar = this.d;
        if (!efbVar.i1 && z && efbVar.o0) {
            efbVar.o0 = false;
            y40 y40Var = efbVar.J0;
            if (y40Var != null && (dfbVar = (dfb) y40Var.c) != null) {
                dfbVar.setSeeking(false);
            }
            xb8 x = efbVar.x();
            if (x != null) {
                x.invalidate();
            }
        }
        efbVar.i1 = z;
        efbVar.U();
    }

    public final void g(boolean z) {
        efb efbVar = this.d;
        efbVar.a1 = z;
        efbVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.t(dialog);
    }

    public final void i(boolean z, boolean z2) {
        efb efbVar = this.d;
        jd6 jd6Var = efbVar.H0;
        if (jd6Var != null) {
            jd6Var.setVisibility(z ? 0 : 8);
        }
        SurfaceView surfaceView = efbVar.G0;
        if (surfaceView != null) {
            surfaceView.setVisibility(z ? 8 : z2 ? 0 : 4);
        }
        iu5 iu5Var = efbVar.F0;
        if (iu5Var != null) {
            iu5Var.setVisibility(z ? 8 : 0);
        }
    }

    public final void j() {
        efb efbVar = this.d;
        l8b l8bVar = this.a;
        if (l8bVar == null) {
            ArrayList arrayList = new ArrayList(this.b);
            int indexOf = arrayList.indexOf(Long.valueOf(efbVar.r0.getCurrentPeerView().getCurrentPeer()));
            if (indexOf < 0) {
                efbVar.o(false);
                return;
            }
            arrayList.remove(indexOf);
            if (efbVar.r0.E(true)) {
                efbVar.r0.K0 = new lw8((Object) this, (Object) arrayList, indexOf, (byte) 24);
                return;
            } else {
                efbVar.o(false);
                return;
            }
        }
        if (efbVar.r0.B0 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(efbVar.r0.B0);
        int indexOf2 = efbVar.r0.getCurrentPeerView() == null ? -1 : arrayList2.indexOf(efbVar.r0.getCurrentPeerView().getCurrentDay());
        if (indexOf2 < 0) {
            efbVar.o(false);
            return;
        }
        arrayList2.remove(indexOf2);
        if (efbVar.r0.E(true)) {
            efbVar.r0.K0 = new w7b((Object) this, (Object) l8bVar, (Object) arrayList2, (byte) 9);
        } else {
            efbVar.o(false);
        }
    }
}
