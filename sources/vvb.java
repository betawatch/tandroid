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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class vvb implements bn8 {
    public final /* synthetic */ fpb a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ ewb d;

    public vvb(ewb ewbVar, fpb fpbVar, ArrayList arrayList, Context context) {
        this.d = ewbVar;
        this.a = fpbVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        ewb ewbVar = this.d;
        if (ewbVar.N == i && ewbVar.M == j) {
            return;
        }
        ewbVar.M = j;
        ewbVar.N = i;
    }

    public final void b(boolean z) {
        ewb ewbVar = this.d;
        e eVar = ewbVar.f;
        if (ewbVar.b) {
            if (ewbVar.c) {
                return;
            }
            if (z) {
                an.Z2(eVar.getParentActivity(), eVar.getClassGuid());
                return;
            } else {
                an.a3(eVar.getParentActivity(), eVar.getClassGuid());
                return;
            }
        }
        WindowManager.LayoutParams layoutParams = ewbVar.r;
        layoutParams.softInputMode = z ? 48 : 16;
        try {
            ewbVar.n.updateViewLayout(ewbVar.s, layoutParams);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, s50 s50Var) {
        long j2;
        dwb dwbVar;
        ewb ewbVar = this.d;
        ArrayList arrayList = ewbVar.P0;
        if (ewbVar.K0 || ewbVar.Y < 0.9f) {
            zm6 zm6Var = ewbVar.H0;
            if (zm6Var != null) {
                zm6Var.e(0L, null);
            }
            ym6 ym6Var = ewbVar.E0;
            if (ym6Var != null) {
                if (ym6Var.n) {
                    ym6Var.d();
                } else {
                    ym6Var.h();
                }
                ewbVar.E0 = null;
            }
            mk4.b("StoryViewer requestPlayer ignored, because closed: " + ewbVar.K0 + ", " + ewbVar.Y);
            s50Var.a = false;
            s50Var.c = null;
            s50Var.b = null;
            return;
        }
        Uri uri2 = ewbVar.I0;
        boolean equals = TextUtils.equals(uri2 == null ? null : uri2.toString(), uri == null ? null : uri.toString());
        if (!equals || (dwbVar = ewbVar.D0) == null) {
            ewbVar.I0 = uri;
            zm6 zm6Var2 = ewbVar.H0;
            if (zm6Var2 != null) {
                zm6Var2.e(0L, null);
            }
            ym6 ym6Var2 = ewbVar.E0;
            if (ym6Var2 != null) {
                if (ym6Var2.n) {
                    ym6Var2.d();
                } else {
                    ym6Var2.h();
                }
                ewbVar.E0 = null;
            }
            dwb dwbVar2 = ewbVar.D0;
            if (dwbVar2 != null) {
                dwbVar2.release(null);
                ewbVar.D0 = null;
            }
            s50 s50Var2 = ewbVar.J0;
            if (s50Var2 != null) {
                s50Var2.c = null;
                s50Var2.b = null;
                s50Var2.a = false;
                s50Var2.e = null;
                s50Var2.f = null;
                s50Var2.d = null;
                s50Var2.m();
                ewbVar.J0 = null;
            }
            if (uri != null) {
                ewbVar.J0 = s50Var;
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        break;
                    }
                    if (((dwb) arrayList.get(i)).uri.equals(uri)) {
                        ewbVar.D0 = (dwb) arrayList.remove(i);
                        break;
                    }
                    i++;
                }
                dwb dwbVar3 = ewbVar.D0;
                if (dwbVar3 == null) {
                    dwbVar3 = new dwb(ewbVar, ewbVar.G0, ewbVar.F0);
                    ewbVar.D0 = dwbVar3;
                    dwbVar3.document = document;
                }
                dwbVar3.uri = uri;
                dwbVar3.setSpeed(ewb.E1);
                s50 s50Var3 = ewbVar.J0;
                dwb dwbVar4 = ewbVar.D0;
                s50Var3.c = dwbVar4;
                s50Var3.a = false;
                s50Var3.e = ewbVar.C0;
                s50Var3.f = ewbVar.F0;
                s50Var3.d = ewbVar.G0;
                s50Var3.b = null;
                TLRPC.Document document2 = dwbVar4.document;
                if (document2 != null) {
                    ul4.M.put(Long.valueOf(document2.id), 3);
                } else {
                    ConcurrentHashMap concurrentHashMap = ul4.L;
                }
                hk4.I(ewbVar.h).i(3, ewbVar.D0.document, null, null, null, null);
                if (j == 0) {
                    long j3 = ewbVar.w1;
                    if (j3 != 0) {
                        ewbVar.J0.a = true;
                        j2 = j3;
                        mk4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                        ((dwb) ewbVar.J0.c).start(false, ewbVar.A(), uri, j2, ewb.G1, ewb.E1);
                        ewbVar.J0.m();
                    }
                }
                j2 = j;
                mk4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                ((dwb) ewbVar.J0.c).start(false, ewbVar.A(), uri, j2, ewb.G1, ewb.E1);
                ewbVar.J0.m();
            } else {
                mk4.b("StoryViewer requestPlayer: url is null (1)");
            }
        } else if (equals) {
            ewbVar.J0 = s50Var;
            s50Var.c = dwbVar;
            s50Var.b = null;
            dwbVar.setSpeed(ewb.E1);
            s50 s50Var4 = ewbVar.J0;
            s50Var4.a = ewbVar.D0.firstFrameRendered;
            s50Var4.e = ewbVar.C0;
            s50Var4.f = ewbVar.F0;
            s50Var4.d = ewbVar.G0;
            mk4.b("StoryViewer requestPlayer: same url");
        }
        i(false, uri != null);
        ewbVar.w1 = 0L;
        ewbVar.U();
    }

    public final void d(float f) {
        ewb ewbVar = this.d;
        if (ewbVar.v0 != f) {
            ewbVar.v0 = f;
            ewbVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.p1 = false;
    }

    public final void f(boolean z) {
        dwb dwbVar;
        ewb ewbVar = this.d;
        if (!ewbVar.i1 && z && ewbVar.o0) {
            ewbVar.o0 = false;
            s50 s50Var = ewbVar.J0;
            if (s50Var != null && (dwbVar = (dwb) s50Var.c) != null) {
                dwbVar.setSeeking(false);
            }
            fn8 x = ewbVar.x();
            if (x != null) {
                x.invalidate();
            }
        }
        ewbVar.i1 = z;
        ewbVar.U();
    }

    public final void g(boolean z) {
        ewb ewbVar = this.d;
        ewbVar.a1 = z;
        ewbVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.t(dialog);
    }

    public final void i(boolean z, boolean z2) {
        ewb ewbVar = this.d;
        zm6 zm6Var = ewbVar.H0;
        if (zm6Var != null) {
            zm6Var.setVisibility(z ? 0 : 8);
        }
        SurfaceView surfaceView = ewbVar.G0;
        if (surfaceView != null) {
            surfaceView.setVisibility(z ? 8 : z2 ? 0 : 4);
        }
        wvb wvbVar = ewbVar.F0;
        if (wvbVar != null) {
            wvbVar.setVisibility(z ? 8 : 0);
        }
    }

    public final void j() {
        ewb ewbVar = this.d;
        fpb fpbVar = this.a;
        if (fpbVar == null) {
            ArrayList arrayList = new ArrayList(this.b);
            int indexOf = arrayList.indexOf(Long.valueOf(ewbVar.r0.getCurrentPeerView().getCurrentPeer()));
            if (indexOf < 0) {
                ewbVar.o(false);
                return;
            }
            arrayList.remove(indexOf);
            if (ewbVar.r0.E(true)) {
                ewbVar.r0.K0 = new p89((Object) this, (Object) arrayList, indexOf, (byte) 26);
                return;
            } else {
                ewbVar.o(false);
                return;
            }
        }
        if (ewbVar.r0.B0 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(ewbVar.r0.B0);
        int indexOf2 = ewbVar.r0.getCurrentPeerView() == null ? -1 : arrayList2.indexOf(ewbVar.r0.getCurrentPeerView().getCurrentDay());
        if (indexOf2 < 0) {
            ewbVar.o(false);
            return;
        }
        arrayList2.remove(indexOf2);
        if (ewbVar.r0.E(true)) {
            ewbVar.r0.K0 = new yob((Object) this, (Object) fpbVar, (Object) arrayList2, (byte) 8);
        } else {
            ewbVar.o(false);
        }
    }
}
