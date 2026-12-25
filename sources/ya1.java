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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class ya1 extends FrameLayout implements w6c, ty7 {
    public static final /* synthetic */ int K = 0;
    public boolean H;
    public final jb I;
    public na1 J;
    public final ag0 a;
    public final ArrayList b;
    public final FrameLayout c;
    public final n4d d;
    public final e e;
    public final ArrayList f;
    public fa1 h;
    public final o4d n;
    public final wa1[] r;
    public ma1 s;
    public int w;
    public final s2b x;
    public int y;

    public ya1(Context context, e eVar, ia5 ia5Var, s2b s2bVar) {
        super(context);
        this.b = new ArrayList();
        this.f = new ArrayList();
        wa1[] wa1VarArr = new wa1[5];
        this.r = wa1VarArr;
        final byte b = 1;
        this.I = new jb(this, b);
        this.e = eVar;
        this.x = s2bVar;
        if (s2bVar != null) {
            setClipChildren(false);
            setClipToPadding(false);
        }
        wa1VarArr[0] = new wa1(uo6.M0(2131750719, null), 0, new oa1(this));
        wa1VarArr[1] = new wa1(uo6.M0(2131748290, null), 1, new ta1(this));
        wa1VarArr[2] = new wa1(uo6.M0(2131744970, null), 2, new qa1(this));
        wa1VarArr[3] = new wa1(uo6.M0(2131747953, null), 3, new va1(this));
        int i = 0;
        while (true) {
            wa1[] wa1VarArr2 = this.r;
            if (i >= wa1VarArr2.length) {
                break;
            }
            wa1 wa1Var = wa1VarArr2[i];
            if (wa1Var != null) {
                this.f.add(i, wa1Var);
            }
            i++;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        o4d o4dVar = s2bVar == null ? new o4d(getContext(), null) : new xn9(context, eVar.getResourceProvider(), s2bVar);
        this.n = o4dVar;
        o4dVar.setAllowDisallowInterceptTouch(false);
        if (ia5Var != null) {
            ia5Var.c(o4dVar);
        }
        addView(o4dVar, eff.d(-1, -1.0f, 48, 0.0f, (ia5Var == null && s2bVar == null) ? 48.0f : 0.0f, 0.0f, 0.0f));
        n4d m = o4dVar.m(ia5Var != null ? -2 : 3, true);
        this.d = m;
        frameLayout.addView(m, eff.c(48.0f, -1));
        if (ia5Var != null) {
            frameLayout.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
        }
        addView(frameLayout, eff.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        o4dVar.setAdapter(new ja1(this, context, ia5Var, eVar, s2bVar));
        LinearLayout linearLayout = new LinearLayout(context);
        f8c.h(d7c.X5, null, linearLayout);
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        addView(linearLayout, eff.c(48.0f, -1));
        cn.X3(linearLayout, false, 1.0f, true, false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ag0 ag0Var = new ag0(true);
        this.a = ag0Var;
        imageView.setImageDrawable(ag0Var);
        int i2 = d7c.s8;
        ag0Var.a(d7c.v0(null, i2, false));
        int i3 = d7c.t8;
        k3a d0 = d7c.d0(d7c.v0(null, i3, false), 1, -1);
        b8c M = f8c.M(i3);
        imageView.setBackground(d0);
        f8c.j(imageView, d0, null, M, null);
        imageView.setContentDescription(uo6.M0(2131751964, null));
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(cn.M(54.0f), -1));
        this.b.add(imageView);
        final byte b2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: ga1
            public final /* synthetic */ ya1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                ya1 ya1Var = this.b;
                switch (b3) {
                    case 0:
                        ya1Var.J.A();
                        break;
                    default:
                        ya1Var.J.clear();
                        break;
                }
            }
        });
        kp kpVar = new kp(context, true, true, true);
        kpVar.setTextSize(cn.M(18.0f));
        kpVar.setTypeface(cn.o());
        f8c.U(kpVar, i2, null);
        linearLayout.addView(kpVar, eff.m(1.0f, 0, -1, 18, 0, 0));
        this.b.add(kpVar);
        t7 t7Var = new t7(context, null, d7c.v0(null, i3, false), d7c.v0(null, i2, false), false, null);
        t7Var.setIcon(R.drawable.msg_clear);
        if (t7Var.getBackground() != null) {
            Drawable background = t7Var.getBackground();
            b8c M2 = f8c.M(i3);
            t7Var.setBackground(background);
            f8c.j(t7Var, background, null, M2, null);
        }
        if (t7Var.getIconView() != null) {
            f8c.s(t7Var.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
        }
        t7Var.setContentDescription(uo6.M0(2131751521, null));
        t7Var.setDuplicateParentStateEnabled(false);
        linearLayout.addView(t7Var, new LinearLayout.LayoutParams(cn.M(54.0f), -1));
        this.b.add(t7Var);
        t7Var.setOnClickListener(new View.OnClickListener(this) { // from class: ga1
            public final /* synthetic */ ya1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                ya1 ya1Var = this.b;
                switch (b3) {
                    case 0:
                        ya1Var.J.A();
                        break;
                    default:
                        ya1Var.J.clear();
                        break;
                }
            }
        });
    }

    public final un9 a(View view) {
        if (view == null) {
            return null;
        }
        return view instanceof xa1 ? ((xa1) view).a : (un9) view;
    }

    public final void b(ea1 ea1Var, pa1 pa1Var) {
        un9 listView = getListView();
        if (pa1Var.e == 2) {
            if (!(listView.getAdapter() instanceof qa1)) {
                return;
            }
            PhotoViewer r0 = PhotoViewer.r0();
            e eVar = this.e;
            r0.U1(null, eVar, null);
            ma1 ma1Var = this.s;
            if (ma1Var == null) {
                ma1Var = new ma1(this);
                this.s = ma1Var;
            }
            ma1Var.a = listView;
            File file = ea1Var.a;
            File file2 = ea1Var.a;
            String lowerCase = file.getName().toLowerCase();
            if (file.getName().endsWith("mp4") || file.getName().endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif")) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new l17(0, file2.getPath(), 0, ea1Var.d == 1, 0, 0));
                PhotoViewer.r0().p1(arrayList, 0, -1, false, this.s, null);
            } else {
                cn.w2(file2, file2.getName(), null, eVar.getParentActivity(), null, false);
            }
        }
        if (pa1Var.e == 3) {
            if (!MediaController.x().H(ea1Var.f)) {
                MediaController.x().Q(ea1Var.f);
            } else if (MediaController.x().G()) {
                MediaController.x().Q(ea1Var.f);
            } else {
                MediaController.x().P(ea1Var.f, true);
            }
        }
    }

    public final void c(ra1 ra1Var, ta1 ta1Var, un9 un9Var) {
        ArrayList arrayList = ta1Var.e;
        PhotoViewer.r0().U1(null, this.e, null);
        ma1 ma1Var = this.s;
        if (ma1Var == null) {
            ma1Var = new ma1(this);
            this.s = ma1Var;
        }
        ma1Var.a = un9Var;
        if (arrayList.indexOf(ra1Var) >= 0) {
            PhotoViewer.r0().p1(ta1Var.r, arrayList.indexOf(ra1Var), -1, false, this.s, null);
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
                wa1[] wa1VarArr = this.r;
                if (i >= wa1VarArr.length) {
                    break;
                }
                wa1 wa1Var = wa1VarArr[i];
                if (wa1Var != null) {
                    if (wa1Var.b == 0 && !this.h.b.isEmpty()) {
                        arrayList2.add(wa1VarArr[i]);
                    } else if (wa1VarArr[i].b == 1 && !this.h.d.isEmpty()) {
                        arrayList2.add(wa1VarArr[i]);
                    } else if (wa1VarArr[i].b == 2 && !this.h.e.isEmpty()) {
                        arrayList2.add(wa1VarArr[i]);
                    } else if (wa1VarArr[i].b == 3 && !this.h.f.isEmpty()) {
                        arrayList2.add(wa1VarArr[i]);
                    } else if (wa1VarArr[i].b == 5 && !this.h.g.isEmpty()) {
                        arrayList2.add(wa1VarArr[i]);
                    } else if (wa1VarArr[i].b == 4 && !this.h.h.isEmpty()) {
                        arrayList2.add(wa1VarArr[i]);
                    }
                }
                i++;
            }
        }
        int size = arrayList2.size();
        o4d o4dVar = this.n;
        if (size == 1 && this.h.a) {
            this.d.setVisibility(8);
            ((ViewGroup.MarginLayoutParams) o4dVar.getLayoutParams()).topMargin = 0;
        }
        int size2 = arrayList.size();
        int size3 = arrayList2.size();
        s2b s2bVar = this.x;
        if (size2 == size3) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((wa1) arrayList.get(i2)).b == ((wa1) arrayList2.get(i2)).b) {
                }
            }
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                ka1 ka1Var = ((wa1) arrayList2.get(i3)).c;
                ((wa1) arrayList2.get(i3)).c.F();
            }
            if (s2bVar == null) {
                s2bVar.s();
                return;
            }
            return;
        }
        o4dVar.D(s2bVar == null);
        while (i3 < arrayList2.size()) {
        }
        if (s2bVar == null) {
        }
    }

    public final void e() {
        int i = 0;
        while (true) {
            o4d o4dVar = this.n;
            if (i >= o4dVar.getViewPages().length) {
                return;
            }
            un9 a = a(o4dVar.getViewPages()[i]);
            if (a != null) {
                cn.Z3(a);
            }
            i++;
        }
    }

    public un9 getListView() {
        return a(this.n.getCurrentView());
    }

    public o4d getViewPager() {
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

    public void setCacheModel(fa1 fa1Var) {
        this.h = fa1Var;
        d();
    }

    public void setDelegate(na1 na1Var) {
        this.J = na1Var;
    }

    public void setTargetTabsPosition(int i) {
        this.y = i;
    }

    @Override // w6c
    public final void updateColors() {
        try {
            this.a.a(d7c.v0(null, d7c.s8, false));
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
