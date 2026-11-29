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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class x81 extends FrameLayout implements tqb, in7 {
    public static final /* synthetic */ int H = 0;
    public boolean E;
    public final gb F;
    public m81 G;
    public final ge0 a;
    public final ArrayList b;
    public final FrameLayout c;
    public final wlc d;
    public final e e;
    public final ArrayList f;
    public d81 h;
    public final xlc n;
    public final v81[] r;
    public k81 s;
    public int w;
    public final rna x;
    public int y;

    public x81(Context context, e eVar, o05 o05Var, rna rnaVar) {
        super(context);
        this.b = new ArrayList();
        this.f = new ArrayList();
        v81[] v81VarArr = new v81[5];
        this.r = v81VarArr;
        final byte b = 1;
        this.F = new gb(this, b);
        this.e = eVar;
        this.x = rnaVar;
        if (rnaVar != null) {
            setClipChildren(false);
            setClipToPadding(false);
        }
        v81VarArr[0] = new v81(nd6.M0(2131750729, null), 0, new n81(this));
        v81VarArr[1] = new v81(nd6.M0(2131748373, null), 1, new s81(this));
        v81VarArr[2] = new v81(nd6.M0(2131745110, null), 2, new p81(this));
        v81VarArr[3] = new v81(nd6.M0(2131748041, null), 3, new u81(this));
        int i = 0;
        while (true) {
            v81[] v81VarArr2 = this.r;
            if (i >= v81VarArr2.length) {
                break;
            }
            v81 v81Var = v81VarArr2[i];
            if (v81Var != null) {
                this.f.add(i, v81Var);
            }
            i++;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        xlc xlcVar = rnaVar == null ? new xlc(getContext(), null) : new y99(context, eVar.getResourceProvider(), rnaVar);
        this.n = xlcVar;
        xlcVar.setAllowDisallowInterceptTouch(false);
        if (o05Var != null) {
            o05Var.c(xlcVar);
        }
        addView(xlcVar, dve.d(-1, -1.0f, 48, 0.0f, (o05Var == null && rnaVar == null) ? 48.0f : 0.0f, 0.0f, 0.0f));
        wlc l = xlcVar.l(o05Var != null ? -2 : 3, true);
        this.d = l;
        frameLayout.addView(l, dve.c(48.0f, -1));
        if (o05Var != null) {
            frameLayout.setPadding(hm.L(4.0f), hm.L(4.0f), hm.L(4.0f), hm.L(4.0f));
        }
        addView(frameLayout, dve.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        xlcVar.setAdapter(new h81(this, context, o05Var, eVar, rnaVar));
        LinearLayout linearLayout = new LinearLayout(context);
        asb.h(brb.d6, null, linearLayout);
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        addView(linearLayout, dve.c(48.0f, -1));
        hm.T3(linearLayout, false, 1.0f, true, false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ge0 ge0Var = new ge0(true);
        this.a = ge0Var;
        imageView.setImageDrawable(ge0Var);
        int i2 = brb.y8;
        ge0Var.a(brb.w0(null, i2, false));
        int i3 = brb.z8;
        hg0 f0 = brb.f0(brb.w0(null, i3, false), 1, -1);
        wrb M = asb.M(i3);
        imageView.setBackground(f0);
        asb.j(imageView, f0, null, M, null);
        imageView.setContentDescription(nd6.M0(2131751974, null));
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(hm.L(54.0f), -1));
        this.b.add(imageView);
        final byte b2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: e81
            public final /* synthetic */ x81 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                x81 x81Var = this.b;
                switch (b3) {
                    case 0:
                        x81Var.G.v();
                        break;
                    default:
                        x81Var.G.clear();
                        break;
                }
            }
        });
        jo joVar = new jo(context, true, true, true);
        joVar.setTextSize(hm.L(18.0f));
        joVar.setTypeface(hm.o());
        asb.U(joVar, i2, null);
        linearLayout.addView(joVar, dve.m(1.0f, 0, -1, 18, 0, 0));
        this.b.add(joVar);
        r7 r7Var = new r7(context, null, brb.w0(null, i3, false), brb.w0(null, i2, false), false, null);
        r7Var.setIcon(R.drawable.msg_clear);
        if (r7Var.getBackground() != null) {
            Drawable background = r7Var.getBackground();
            wrb M2 = asb.M(i3);
            r7Var.setBackground(background);
            asb.j(r7Var, background, null, M2, null);
        }
        if (r7Var.getIconView() != null) {
            asb.s(r7Var.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
        }
        r7Var.setContentDescription(nd6.M0(2131751531, null));
        r7Var.setDuplicateParentStateEnabled(false);
        linearLayout.addView(r7Var, new LinearLayout.LayoutParams(hm.L(54.0f), -1));
        this.b.add(r7Var);
        r7Var.setOnClickListener(new View.OnClickListener(this) { // from class: e81
            public final /* synthetic */ x81 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                x81 x81Var = this.b;
                switch (b3) {
                    case 0:
                        x81Var.G.v();
                        break;
                    default:
                        x81Var.G.clear();
                        break;
                }
            }
        });
    }

    public final u99 a(View view) {
        if (view == null) {
            return null;
        }
        return view instanceof w81 ? ((w81) view).a : (u99) view;
    }

    public final void b(c81 c81Var, o81 o81Var) {
        u99 listView = getListView();
        if (o81Var.e == 2) {
            if (!(listView.getAdapter() instanceof p81)) {
                return;
            }
            PhotoViewer r0 = PhotoViewer.r0();
            e eVar = this.e;
            r0.T1(null, eVar, null);
            k81 k81Var = this.s;
            if (k81Var == null) {
                k81Var = new k81(this);
                this.s = k81Var;
            }
            k81Var.a = listView;
            File file = c81Var.a;
            File file2 = c81Var.a;
            String lowerCase = file.getName().toLowerCase();
            if (file.getName().endsWith("mp4") || file.getName().endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif")) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new lq6(0, file2.getPath(), 0, c81Var.d == 1, 0, 0));
                PhotoViewer.r0().o1(arrayList, 0, -1, false, this.s, null);
            } else {
                hm.s2(file2, file2.getName(), null, eVar.getParentActivity(), null, false);
            }
        }
        if (o81Var.e == 3) {
            if (!MediaController.z().H(c81Var.f)) {
                MediaController.z().V(c81Var.f);
            } else if (MediaController.z().G()) {
                MediaController.z().V(c81Var.f);
            } else {
                MediaController.z().U(c81Var.f, true);
            }
        }
    }

    public final void c(q81 q81Var, s81 s81Var, u99 u99Var) {
        ArrayList arrayList = s81Var.e;
        PhotoViewer.r0().T1(null, this.e, null);
        k81 k81Var = this.s;
        if (k81Var == null) {
            k81Var = new k81(this);
            this.s = k81Var;
        }
        k81Var.a = u99Var;
        if (arrayList.indexOf(q81Var) >= 0) {
            PhotoViewer.r0().o1(s81Var.r, arrayList.indexOf(q81Var), -1, false, this.s, null);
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
                v81[] v81VarArr = this.r;
                if (i >= v81VarArr.length) {
                    break;
                }
                v81 v81Var = v81VarArr[i];
                if (v81Var != null) {
                    if (v81Var.b == 0 && !this.h.b.isEmpty()) {
                        arrayList2.add(v81VarArr[i]);
                    } else if (v81VarArr[i].b == 1 && !this.h.d.isEmpty()) {
                        arrayList2.add(v81VarArr[i]);
                    } else if (v81VarArr[i].b == 2 && !this.h.e.isEmpty()) {
                        arrayList2.add(v81VarArr[i]);
                    } else if (v81VarArr[i].b == 3 && !this.h.f.isEmpty()) {
                        arrayList2.add(v81VarArr[i]);
                    } else if (v81VarArr[i].b == 5 && !this.h.g.isEmpty()) {
                        arrayList2.add(v81VarArr[i]);
                    } else if (v81VarArr[i].b == 4 && !this.h.h.isEmpty()) {
                        arrayList2.add(v81VarArr[i]);
                    }
                }
                i++;
            }
        }
        int size = arrayList2.size();
        xlc xlcVar = this.n;
        if (size == 1 && this.h.a) {
            this.d.setVisibility(8);
            ((ViewGroup.MarginLayoutParams) xlcVar.getLayoutParams()).topMargin = 0;
        }
        int size2 = arrayList.size();
        int size3 = arrayList2.size();
        rna rnaVar = this.x;
        if (size2 == size3) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((v81) arrayList.get(i2)).b == ((v81) arrayList2.get(i2)).b) {
                }
            }
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                i81 i81Var = ((v81) arrayList2.get(i3)).c;
                ((v81) arrayList2.get(i3)).c.F();
            }
            if (rnaVar == null) {
                rnaVar.s();
                return;
            }
            return;
        }
        xlcVar.E(rnaVar == null);
        while (i3 < arrayList2.size()) {
        }
        if (rnaVar == null) {
        }
    }

    public final void e() {
        int i = 0;
        while (true) {
            xlc xlcVar = this.n;
            if (i >= xlcVar.getViewPages().length) {
                return;
            }
            u99 a = a(xlcVar.getViewPages()[i]);
            if (a != null) {
                hm.V3(a);
            }
            i++;
        }
    }

    public u99 getListView() {
        return a(this.n.getCurrentView());
    }

    public xlc getViewPager() {
        return this.n;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this.F);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(this.F);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }

    public void setCacheModel(d81 d81Var) {
        this.h = d81Var;
        d();
    }

    public void setDelegate(m81 m81Var) {
        this.G = m81Var;
    }

    public void setTargetTabsPosition(int i) {
        this.y = i;
    }

    @Override // tqb
    public final void updateColors() {
        try {
            this.a.a(brb.w0(null, brb.y8, false));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
