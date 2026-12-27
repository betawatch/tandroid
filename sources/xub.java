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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class xub implements bm8 {
    public final /* synthetic */ gob a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ gvb d;

    public xub(gvb gvbVar, gob gobVar, ArrayList arrayList, Context context) {
        this.d = gvbVar;
        this.a = gobVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        gvb gvbVar = this.d;
        if (gvbVar.N == i && gvbVar.M == j) {
            return;
        }
        gvbVar.M = j;
        gvbVar.N = i;
    }

    public final void b(boolean z) {
        gvb gvbVar = this.d;
        e eVar = gvbVar.f;
        if (gvbVar.b) {
            if (gvbVar.c) {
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
        WindowManager.LayoutParams layoutParams = gvbVar.r;
        layoutParams.softInputMode = z ? 48 : 16;
        try {
            gvbVar.n.updateViewLayout(gvbVar.s, layoutParams);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, s50 s50Var) {
        long j2;
        fvb fvbVar;
        gvb gvbVar = this.d;
        ArrayList arrayList = gvbVar.P0;
        if (gvbVar.K0 || gvbVar.Y < 0.9f) {
            xm6 xm6Var = gvbVar.H0;
            if (xm6Var != null) {
                xm6Var.e(0L, null);
            }
            wm6 wm6Var = gvbVar.E0;
            if (wm6Var != null) {
                if (wm6Var.n) {
                    wm6Var.d();
                } else {
                    wm6Var.h();
                }
                gvbVar.E0 = null;
            }
            lk4.b("StoryViewer requestPlayer ignored, because closed: " + gvbVar.K0 + ", " + gvbVar.Y);
            s50Var.a = false;
            s50Var.c = null;
            s50Var.b = null;
            return;
        }
        Uri uri2 = gvbVar.I0;
        boolean equals = TextUtils.equals(uri2 == null ? null : uri2.toString(), uri == null ? null : uri.toString());
        if (!equals || (fvbVar = gvbVar.D0) == null) {
            gvbVar.I0 = uri;
            xm6 xm6Var2 = gvbVar.H0;
            if (xm6Var2 != null) {
                xm6Var2.e(0L, null);
            }
            wm6 wm6Var2 = gvbVar.E0;
            if (wm6Var2 != null) {
                if (wm6Var2.n) {
                    wm6Var2.d();
                } else {
                    wm6Var2.h();
                }
                gvbVar.E0 = null;
            }
            fvb fvbVar2 = gvbVar.D0;
            if (fvbVar2 != null) {
                fvbVar2.release(null);
                gvbVar.D0 = null;
            }
            s50 s50Var2 = gvbVar.J0;
            if (s50Var2 != null) {
                s50Var2.c = null;
                s50Var2.b = null;
                s50Var2.a = false;
                s50Var2.e = null;
                s50Var2.f = null;
                s50Var2.d = null;
                s50Var2.m();
                gvbVar.J0 = null;
            }
            if (uri != null) {
                gvbVar.J0 = s50Var;
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        break;
                    }
                    if (((fvb) arrayList.get(i)).uri.equals(uri)) {
                        gvbVar.D0 = (fvb) arrayList.remove(i);
                        break;
                    }
                    i++;
                }
                fvb fvbVar3 = gvbVar.D0;
                if (fvbVar3 == null) {
                    fvbVar3 = new fvb(gvbVar, gvbVar.G0, gvbVar.F0);
                    gvbVar.D0 = fvbVar3;
                    fvbVar3.document = document;
                }
                fvbVar3.uri = uri;
                fvbVar3.setSpeed(gvb.E1);
                s50 s50Var3 = gvbVar.J0;
                fvb fvbVar4 = gvbVar.D0;
                s50Var3.c = fvbVar4;
                s50Var3.a = false;
                s50Var3.e = gvbVar.C0;
                s50Var3.f = gvbVar.F0;
                s50Var3.d = gvbVar.G0;
                s50Var3.b = null;
                TLRPC.Document document2 = fvbVar4.document;
                if (document2 != null) {
                    tl4.M.put(Long.valueOf(document2.id), 3);
                } else {
                    ConcurrentHashMap concurrentHashMap = tl4.L;
                }
                gk4.I(gvbVar.h).i(3, gvbVar.D0.document, null, null, null, null);
                if (j == 0) {
                    long j3 = gvbVar.w1;
                    if (j3 != 0) {
                        gvbVar.J0.a = true;
                        j2 = j3;
                        lk4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                        ((fvb) gvbVar.J0.c).start(false, gvbVar.A(), uri, j2, gvb.G1, gvb.E1);
                        gvbVar.J0.m();
                    }
                }
                j2 = j;
                lk4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                ((fvb) gvbVar.J0.c).start(false, gvbVar.A(), uri, j2, gvb.G1, gvb.E1);
                gvbVar.J0.m();
            } else {
                lk4.b("StoryViewer requestPlayer: url is null (1)");
            }
        } else if (equals) {
            gvbVar.J0 = s50Var;
            s50Var.c = fvbVar;
            s50Var.b = null;
            fvbVar.setSpeed(gvb.E1);
            s50 s50Var4 = gvbVar.J0;
            s50Var4.a = gvbVar.D0.firstFrameRendered;
            s50Var4.e = gvbVar.C0;
            s50Var4.f = gvbVar.F0;
            s50Var4.d = gvbVar.G0;
            lk4.b("StoryViewer requestPlayer: same url");
        }
        i(false, uri != null);
        gvbVar.w1 = 0L;
        gvbVar.U();
    }

    public final void d(float f) {
        gvb gvbVar = this.d;
        if (gvbVar.v0 != f) {
            gvbVar.v0 = f;
            gvbVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.p1 = false;
    }

    public final void f(boolean z) {
        fvb fvbVar;
        gvb gvbVar = this.d;
        if (!gvbVar.i1 && z && gvbVar.o0) {
            gvbVar.o0 = false;
            s50 s50Var = gvbVar.J0;
            if (s50Var != null && (fvbVar = (fvb) s50Var.c) != null) {
                fvbVar.setSeeking(false);
            }
            fm8 x = gvbVar.x();
            if (x != null) {
                x.invalidate();
            }
        }
        gvbVar.i1 = z;
        gvbVar.U();
    }

    public final void g(boolean z) {
        gvb gvbVar = this.d;
        gvbVar.a1 = z;
        gvbVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.t(dialog);
    }

    public final void i(boolean z, boolean z2) {
        gvb gvbVar = this.d;
        xm6 xm6Var = gvbVar.H0;
        if (xm6Var != null) {
            xm6Var.setVisibility(z ? 0 : 8);
        }
        SurfaceView surfaceView = gvbVar.G0;
        if (surfaceView != null) {
            surfaceView.setVisibility(z ? 8 : z2 ? 0 : 4);
        }
        yub yubVar = gvbVar.F0;
        if (yubVar != null) {
            yubVar.setVisibility(z ? 8 : 0);
        }
    }

    public final void j() {
        gvb gvbVar = this.d;
        gob gobVar = this.a;
        if (gobVar == null) {
            ArrayList arrayList = new ArrayList(this.b);
            int indexOf = arrayList.indexOf(Long.valueOf(gvbVar.r0.getCurrentPeerView().getCurrentPeer()));
            if (indexOf < 0) {
                gvbVar.o(false);
                return;
            }
            arrayList.remove(indexOf);
            if (gvbVar.r0.E(true)) {
                gvbVar.r0.K0 = new q79((Object) this, (Object) arrayList, indexOf, (byte) 26);
                return;
            } else {
                gvbVar.o(false);
                return;
            }
        }
        if (gvbVar.r0.B0 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(gvbVar.r0.B0);
        int indexOf2 = gvbVar.r0.getCurrentPeerView() == null ? -1 : arrayList2.indexOf(gvbVar.r0.getCurrentPeerView().getCurrentDay());
        if (indexOf2 < 0) {
            gvbVar.o(false);
            return;
        }
        arrayList2.remove(indexOf2);
        if (gvbVar.r0.E(true)) {
            gvbVar.r0.K0 = new znb(this, gobVar, arrayList2, (byte) 7);
        } else {
            gvbVar.o(false);
        }
    }
}
