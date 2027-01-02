// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class y81 extends FrameLayout implements xue, jm7 {
    public static final /* synthetic */ int K = 0;
    public boolean H;
    public final jb I;
    public n81 J;
    public final ye0 a;
    public final ArrayList b;
    public final FrameLayout c;
    public final rrf d;
    public final e e;
    public final ArrayList f;
    public f81 h;
    public final srf n;
    public final w81[] r;
    public m81 s;
    public int w;
    public final ria x;
    public int y;

    public y81(Context context, e eVar, n15 n15Var, ria riaVar) {
        super(context);
        this.b = new ArrayList();
        this.f = new ArrayList();
        w81[] w81VarArr = new w81[5];
        this.r = w81VarArr;
        final byte b = 1;
        this.I = new jb(this, b);
        this.e = eVar;
        this.x = riaVar;
        if (riaVar != null) {
            setClipChildren(false);
            setClipToPadding(false);
        }
        w81VarArr[0] = new w81(md6.M0(2131750719, null), 0, new o81(this));
        w81VarArr[1] = new w81(md6.M0(2131748257, null), 1, new t81(this));
        w81VarArr[2] = new w81(md6.M0(2131744937, null), 2, new q81(this));
        w81VarArr[3] = new w81(md6.M0(2131747920, null), 3, new v81(this));
        int i = 0;
        while (true) {
            w81[] w81VarArr2 = this.r;
            if (i >= w81VarArr2.length) {
                break;
            }
            w81 w81Var = w81VarArr2[i];
            if (w81Var != null) {
                this.f.add(i, w81Var);
            }
            i++;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        srf srfVar = riaVar == null ? new srf(getContext(), null) : new b89(context, eVar.getResourceProvider(), riaVar);
        this.n = srfVar;
        srfVar.setAllowDisallowInterceptTouch(false);
        if (n15Var != null) {
            n15Var.c(srfVar);
        }
        addView(srfVar, f2i.d(-1, -1.0f, 48, 0.0f, (n15Var == null && riaVar == null) ? 48.0f : 0.0f, 0.0f, 0.0f));
        rrf m = srfVar.m(n15Var != null ? -2 : 3, true);
        this.d = m;
        frameLayout.addView(m, f2i.c(48.0f, -1));
        if (n15Var != null) {
            frameLayout.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        }
        addView(frameLayout, f2i.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        srfVar.setAdapter(new j81(this, context, n15Var, eVar, riaVar));
        LinearLayout linearLayout = new LinearLayout(context);
        fwe.h(eve.X5, null, linearLayout);
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        addView(linearLayout, f2i.c(48.0f, -1));
        pm.Y3(linearLayout, false, 1.0f, true, false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ye0 ye0Var = new ye0(true);
        this.a = ye0Var;
        imageView.setImageDrawable(ye0Var);
        int i2 = eve.s8;
        ye0Var.a(eve.v0(null, i2, false));
        int i3 = eve.t8;
        km9 d0 = eve.d0(eve.v0(null, i3, false), 1, -1);
        bwe M = fwe.M(i3);
        imageView.setBackground(d0);
        fwe.j(imageView, d0, null, M, null);
        imageView.setContentDescription(md6.M0(2131751964, null));
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(pm.M(54.0f), -1));
        this.b.add(imageView);
        final byte b2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: g81
            public final /* synthetic */ y81 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                y81 y81Var = this.b;
                switch (b3) {
                    case 0:
                        y81Var.J.M0();
                        break;
                    default:
                        y81Var.J.clear();
                        break;
                }
            }
        });
        xo xoVar = new xo(context, true, true, true);
        xoVar.setTextSize(pm.M(18.0f));
        xoVar.setTypeface(pm.o());
        fwe.U(xoVar, i2, null);
        linearLayout.addView(xoVar, f2i.m(1.0f, 0, -1, 18, 0, 0));
        this.b.add(xoVar);
        t7 t7Var = new t7(context, null, eve.v0(null, i3, false), eve.v0(null, i2, false), false, null);
        t7Var.setIcon(R.drawable.msg_clear);
        if (t7Var.getBackground() != null) {
            Drawable background = t7Var.getBackground();
            bwe M2 = fwe.M(i3);
            t7Var.setBackground(background);
            fwe.j(t7Var, background, null, M2, null);
        }
        if (t7Var.getIconView() != null) {
            fwe.s(t7Var.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
        }
        t7Var.setContentDescription(md6.M0(2131751521, null));
        t7Var.setDuplicateParentStateEnabled(false);
        linearLayout.addView(t7Var, new LinearLayout.LayoutParams(pm.M(54.0f), -1));
        this.b.add(t7Var);
        t7Var.setOnClickListener(new View.OnClickListener(this) { // from class: g81
            public final /* synthetic */ y81 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                y81 y81Var = this.b;
                switch (b3) {
                    case 0:
                        y81Var.J.M0();
                        break;
                    default:
                        y81Var.J.clear();
                        break;
                }
            }
        });
    }

    public final a89 a(View view) {
        if (view == null) {
            return null;
        }
        return view instanceof x81 ? ((x81) view).a : (a89) view;
    }

    public final void b(e81 e81Var, p81 p81Var) {
        a89 listView = getListView();
        if (p81Var.e == 2) {
            if (!(listView.getAdapter() instanceof q81)) {
                return;
            }
            PhotoViewer s0 = PhotoViewer.s0();
            e eVar = this.e;
            s0.U1(null, eVar, null);
            m81 m81Var = this.s;
            if (m81Var == null) {
                m81Var = new m81(this);
                this.s = m81Var;
            }
            m81Var.a = listView;
            File file = e81Var.a;
            File file2 = e81Var.a;
            String lowerCase = file.getName().toLowerCase();
            if (file.getName().endsWith("mp4") || file.getName().endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif")) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new vp6(0, file2.getPath(), 0, e81Var.d == 1, 0, 0));
                PhotoViewer.s0().p1(arrayList, 0, -1, false, this.s, null);
            } else {
                pm.w2(file2, file2.getName(), null, eVar.getParentActivity(), null, false);
            }
        }
        if (p81Var.e == 3) {
            if (!MediaController.x().H(e81Var.f)) {
                MediaController.x().Q(e81Var.f);
            } else if (MediaController.x().G()) {
                MediaController.x().Q(e81Var.f);
            } else {
                MediaController.x().P(e81Var.f, true);
            }
        }
    }

    public final void c(r81 r81Var, t81 t81Var, a89 a89Var) {
        ArrayList arrayList = t81Var.e;
        PhotoViewer.s0().U1(null, this.e, null);
        m81 m81Var = this.s;
        if (m81Var == null) {
            m81Var = new m81(this);
            this.s = m81Var;
        }
        m81Var.a = a89Var;
        if (arrayList.indexOf(r81Var) >= 0) {
            PhotoViewer.s0().p1(t81Var.r, arrayList.indexOf(r81Var), -1, false, this.s, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00f8 A[LOOP:2: B:65:0x00f2->B:67:0x00f8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        if (this.h != null) {
            int i = 0;
            while (true) {
                w81[] w81VarArr = this.r;
                if (i >= w81VarArr.length) {
                    break;
                }
                w81 w81Var = w81VarArr[i];
                if (w81Var != null) {
                    if (w81Var.b == 0 && !this.h.b.isEmpty()) {
                        arrayList2.add(w81VarArr[i]);
                    } else if (w81VarArr[i].b == 1 && !this.h.d.isEmpty()) {
                        arrayList2.add(w81VarArr[i]);
                    } else if (w81VarArr[i].b == 2 && !this.h.e.isEmpty()) {
                        arrayList2.add(w81VarArr[i]);
                    } else if (w81VarArr[i].b == 3 && !this.h.f.isEmpty()) {
                        arrayList2.add(w81VarArr[i]);
                    } else if (w81VarArr[i].b == 5 && !this.h.g.isEmpty()) {
                        arrayList2.add(w81VarArr[i]);
                    } else if (w81VarArr[i].b == 4 && !this.h.h.isEmpty()) {
                        arrayList2.add(w81VarArr[i]);
                    }
                }
                i++;
            }
        }
        int size = arrayList2.size();
        srf srfVar = this.n;
        if (size == 1 && this.h.a) {
            this.d.setVisibility(8);
            ((ViewGroup.MarginLayoutParams) srfVar.getLayoutParams()).topMargin = 0;
        }
        int size2 = arrayList.size();
        int size3 = arrayList2.size();
        ria riaVar = this.x;
        if (size2 == size3) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((w81) arrayList.get(i2)).b == ((w81) arrayList2.get(i2)).b) {
                }
            }
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                k81 k81Var = ((w81) arrayList2.get(i3)).c;
                ((w81) arrayList2.get(i3)).c.F();
            }
            if (riaVar == null) {
                riaVar.s();
                return;
            }
            return;
        }
        srfVar.D(riaVar == null);
        while (i3 < arrayList2.size()) {
        }
        if (riaVar == null) {
        }
    }

    public final void e() {
        int i = 0;
        while (true) {
            srf srfVar = this.n;
            if (i >= srfVar.getViewPages().length) {
                return;
            }
            a89 a = a(srfVar.getViewPages()[i]);
            if (a != null) {
                pm.a4(a);
            }
            i++;
        }
    }

    public a89 getListView() {
        return a(this.n.getCurrentView());
    }

    public srf getViewPager() {
        return this.n;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this.I);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(this.I);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }

    public void setCacheModel(f81 f81Var) {
        this.h = f81Var;
        d();
    }

    public void setDelegate(n81 n81Var) {
        this.J = n81Var;
    }

    public void setTargetTabsPosition(int i) {
        this.y = i;
    }

    @Override // xue
    public final void updateColors() {
        try {
            this.a.a(eve.v0(null, eve.s8, false));
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
