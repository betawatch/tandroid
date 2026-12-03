// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class vi1 extends FrameLayout implements ptb {
    public final int a;
    public final stb b;
    public final ArrayList c;
    public final nub d;
    public final ln4 e;
    public boolean f;
    public final ti1 h;
    public boolean n;
    public qic r;
    public String s;
    public TLRPC.WallPaper w;
    public final HashMap x;
    public final HashMap y;

    public vi1(int i, stb stbVar, Activity activity) {
        super(activity);
        this.c = new ArrayList();
        this.x = new HashMap();
        this.y = new HashMap();
        this.a = i;
        this.b = stbVar;
        ln4 ln4Var = new ln4(getContext(), stbVar);
        this.e = ln4Var;
        ln4Var.setViewType(14);
        ln4Var.setVisibility(0);
        addView(ln4Var, tye.d(-1, 104.0f, 8388611, 16.0f, 13.0f, 16.0f, 6.0f));
        nub nubVar = new nub(activity, stbVar, (byte) 2);
        this.d = nubVar;
        nubVar.setClipToPadding(false);
        nubVar.setPadding(ol.M(16.0f), ol.M(13.0f), ol.M(16.0f), ol.M(6.0f));
        getContext();
        v86 v86Var = new v86();
        v86Var.i1(0);
        nubVar.setLayoutManager(v86Var);
        nubVar.setAlpha(0.0f);
        ti1 ti1Var = new ti1(this, i, stbVar);
        this.h = ti1Var;
        nubVar.setAdapter(ti1Var);
        addView(nubVar, tye.c(130.0f, -1));
        nubVar.setOnItemClickListener(new u(this, (byte) 8));
        qg2 e = qg2.e(i);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        e.o(new ui1(this, i), true);
        if (this.n) {
            ol.U3(ln4Var, false, 1.0f, true, false);
        } else {
            ol.U3(ln4Var, true, 1.0f, true, false);
        }
    }

    public final void a(String str, boolean z) {
        ArrayList arrayList;
        int S;
        this.s = str;
        int i = -1;
        int i2 = 0;
        while (true) {
            arrayList = this.c;
            boolean z2 = true;
            if (i2 >= arrayList.size()) {
                break;
            }
            dg2 dg2Var = (dg2) arrayList.get(i2);
            if (!TextUtils.equals(this.s, dg2Var.a()) && (!TextUtils.isEmpty(str) || !dg2Var.a.a)) {
                z2 = false;
            }
            dg2Var.d = z2;
            if (z2) {
                i = i2;
            }
            i2++;
        }
        nub nubVar = this.d;
        if (i >= 0 && !z && (nubVar.getLayoutManager() instanceof v86)) {
            ((v86) nubVar.getLayoutManager()).g1(i, (ol.q.x - ol.M(83.0f)) / 2);
        }
        for (int i3 = 0; i3 < nubVar.getChildCount(); i3++) {
            View childAt = nubVar.getChildAt(i3);
            if ((childAt instanceof xwb) && (S = RecyclerView.S(childAt)) >= 0 && S < arrayList.size()) {
                ((xwb) childAt).h(((dg2) arrayList.get(S)).d, true);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setGalleryWallpaper(TLRPC.WallPaper wallPaper) {
        this.w = wallPaper;
        ol.e0(this.d, new ri1(this, (byte) 1));
        if (this.w != null) {
            ArrayList arrayList = this.c;
            if ((arrayList.isEmpty() || ((dg2) arrayList.get(0)).a.a) && this.f) {
                arrayList.add(0, new dg2(h14.a(this.a)));
                this.h.f();
            }
        }
    }

    public void setOnEmoticonSelected(qic qicVar) {
        this.r = qicVar;
    }

    public void setWithRemovedStub(boolean z) {
        this.f = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // ptb
    public final void updateColors() {
        ti1 ti1Var;
        stb stbVar = this.b;
        ?? b = stbVar != null ? stbVar.b() : xtb.I.o();
        byte b2 = 0;
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                break;
            }
            dg2 dg2Var = (dg2) arrayList.get(i);
            if (dg2Var.c != b) {
                dg2Var.c = b;
                z = true;
            }
            i++;
        }
        nub nubVar = this.d;
        if (nubVar != null) {
            ol.e0(nubVar, new ri1(this, b2));
            if (!z || (ti1Var = this.h) == null) {
                return;
            }
            ti1Var.f();
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
