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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class x71 extends FrameLayout implements qrb, pn7 {
    public static final /* synthetic */ int H = 0;
    public boolean E;
    public final gb F;
    public m71 G;
    public final gd0 a;
    public final ArrayList b;
    public final FrameLayout c;
    public final tmc d;
    public final e e;
    public final ArrayList f;
    public e71 h;
    public final umc n;
    public final v71[] r;
    public l71 s;
    public int w;
    public final poa x;
    public int y;

    public x71(Context context, e eVar, n05 n05Var, poa poaVar) {
        super(context);
        this.b = new ArrayList();
        this.f = new ArrayList();
        v71[] v71VarArr = new v71[5];
        this.r = v71VarArr;
        final byte b = 1;
        this.F = new gb(this, b);
        this.e = eVar;
        this.x = poaVar;
        if (poaVar != null) {
            setClipChildren(false);
            setClipToPadding(false);
        }
        v71VarArr[0] = new v71(xd6.M0(2131750753, null), 0, new n71(this));
        v71VarArr[1] = new v71(xd6.M0(2131748397, null), 1, new s71(this));
        v71VarArr[2] = new v71(xd6.M0(2131745134, null), 2, new p71(this));
        v71VarArr[3] = new v71(xd6.M0(2131748065, null), 3, new u71(this));
        int i = 0;
        while (true) {
            v71[] v71VarArr2 = this.r;
            if (i >= v71VarArr2.length) {
                break;
            }
            v71 v71Var = v71VarArr2[i];
            if (v71Var != null) {
                this.f.add(i, v71Var);
            }
            i++;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        umc umcVar = poaVar == null ? new umc(getContext(), null) : new va9(context, eVar.getResourceProvider(), poaVar);
        this.n = umcVar;
        umcVar.setAllowDisallowInterceptTouch(false);
        if (n05Var != null) {
            n05Var.c(umcVar);
        }
        addView(umcVar, rwe.d(-1, -1.0f, 48, 0.0f, (n05Var == null && poaVar == null) ? 48.0f : 0.0f, 0.0f, 0.0f));
        tmc l = umcVar.l(n05Var != null ? -2 : 3, true);
        this.d = l;
        frameLayout.addView(l, rwe.c(48.0f, -1));
        if (n05Var != null) {
            frameLayout.setPadding(hl.M(4.0f), hl.M(4.0f), hl.M(4.0f), hl.M(4.0f));
        }
        addView(frameLayout, rwe.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        umcVar.setAdapter(new i71(this, context, n05Var, eVar, poaVar));
        LinearLayout linearLayout = new LinearLayout(context);
        vsb.h(xrb.d6, null, linearLayout);
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        addView(linearLayout, rwe.c(48.0f, -1));
        hl.U3(linearLayout, false, 1.0f, true, false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        gd0 gd0Var = new gd0(true);
        this.a = gd0Var;
        imageView.setImageDrawable(gd0Var);
        int i2 = xrb.y8;
        gd0Var.a(xrb.w0(null, i2, false));
        int i3 = xrb.z8;
        hf0 f0 = xrb.f0(xrb.w0(null, i3, false), 1, -1);
        rsb M = vsb.M(i3);
        imageView.setBackground(f0);
        vsb.j(imageView, f0, null, M, null);
        imageView.setContentDescription(xd6.M0(2131751998, null));
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(hl.M(54.0f), -1));
        this.b.add(imageView);
        final byte b2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: f71
            public final /* synthetic */ x71 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                x71 x71Var = this.b;
                switch (b3) {
                    case 0:
                        x71Var.G.v();
                        break;
                    default:
                        x71Var.G.clear();
                        break;
                }
            }
        });
        in inVar = new in(context, true, true, true);
        inVar.setTextSize(hl.M(18.0f));
        inVar.setTypeface(hl.o());
        vsb.U(inVar, i2, null);
        linearLayout.addView(inVar, rwe.m(1.0f, 0, -1, 18, 0, 0));
        this.b.add(inVar);
        r7 r7Var = new r7(context, null, xrb.w0(null, i3, false), xrb.w0(null, i2, false), false, null);
        r7Var.setIcon(R.drawable.msg_clear);
        if (r7Var.getBackground() != null) {
            Drawable background = r7Var.getBackground();
            rsb M2 = vsb.M(i3);
            r7Var.setBackground(background);
            vsb.j(r7Var, background, null, M2, null);
        }
        if (r7Var.getIconView() != null) {
            vsb.s(r7Var.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
        }
        r7Var.setContentDescription(xd6.M0(2131751555, null));
        r7Var.setDuplicateParentStateEnabled(false);
        linearLayout.addView(r7Var, new LinearLayout.LayoutParams(hl.M(54.0f), -1));
        this.b.add(r7Var);
        r7Var.setOnClickListener(new View.OnClickListener(this) { // from class: f71
            public final /* synthetic */ x71 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                x71 x71Var = this.b;
                switch (b3) {
                    case 0:
                        x71Var.G.v();
                        break;
                    default:
                        x71Var.G.clear();
                        break;
                }
            }
        });
    }

    public final ra9 a(View view) {
        if (view == null) {
            return null;
        }
        return view instanceof w71 ? ((w71) view).a : (ra9) view;
    }

    public final void b(d71 d71Var, o71 o71Var) {
        ra9 listView = getListView();
        if (o71Var.e == 2) {
            if (!(listView.getAdapter() instanceof p71)) {
                return;
            }
            PhotoViewer r0 = PhotoViewer.r0();
            e eVar = this.e;
            r0.T1(null, eVar, null);
            l71 l71Var = this.s;
            if (l71Var == null) {
                l71Var = new l71(this);
                this.s = l71Var;
            }
            l71Var.a = listView;
            File file = d71Var.a;
            File file2 = d71Var.a;
            String lowerCase = file.getName().toLowerCase();
            if (file.getName().endsWith("mp4") || file.getName().endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif")) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new uq6(0, file2.getPath(), 0, d71Var.d == 1, 0, 0));
                PhotoViewer.r0().o1(arrayList, 0, -1, false, this.s, null);
            } else {
                hl.t2(file2, file2.getName(), null, eVar.getParentActivity(), null, false);
            }
        }
        if (o71Var.e == 3) {
            if (!MediaController.z().H(d71Var.f)) {
                MediaController.z().V(d71Var.f);
            } else if (MediaController.z().G()) {
                MediaController.z().V(d71Var.f);
            } else {
                MediaController.z().U(d71Var.f, true);
            }
        }
    }

    public final void c(q71 q71Var, s71 s71Var, ra9 ra9Var) {
        ArrayList arrayList = s71Var.e;
        PhotoViewer.r0().T1(null, this.e, null);
        l71 l71Var = this.s;
        if (l71Var == null) {
            l71Var = new l71(this);
            this.s = l71Var;
        }
        l71Var.a = ra9Var;
        if (arrayList.indexOf(q71Var) >= 0) {
            PhotoViewer.r0().o1(s71Var.r, arrayList.indexOf(q71Var), -1, false, this.s, null);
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
                v71[] v71VarArr = this.r;
                if (i >= v71VarArr.length) {
                    break;
                }
                v71 v71Var = v71VarArr[i];
                if (v71Var != null) {
                    if (v71Var.b == 0 && !this.h.b.isEmpty()) {
                        arrayList2.add(v71VarArr[i]);
                    } else if (v71VarArr[i].b == 1 && !this.h.d.isEmpty()) {
                        arrayList2.add(v71VarArr[i]);
                    } else if (v71VarArr[i].b == 2 && !this.h.e.isEmpty()) {
                        arrayList2.add(v71VarArr[i]);
                    } else if (v71VarArr[i].b == 3 && !this.h.f.isEmpty()) {
                        arrayList2.add(v71VarArr[i]);
                    } else if (v71VarArr[i].b == 5 && !this.h.g.isEmpty()) {
                        arrayList2.add(v71VarArr[i]);
                    } else if (v71VarArr[i].b == 4 && !this.h.h.isEmpty()) {
                        arrayList2.add(v71VarArr[i]);
                    }
                }
                i++;
            }
        }
        int size = arrayList2.size();
        umc umcVar = this.n;
        if (size == 1 && this.h.a) {
            this.d.setVisibility(8);
            ((ViewGroup.MarginLayoutParams) umcVar.getLayoutParams()).topMargin = 0;
        }
        int size2 = arrayList.size();
        int size3 = arrayList2.size();
        poa poaVar = this.x;
        if (size2 == size3) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((v71) arrayList.get(i2)).b == ((v71) arrayList2.get(i2)).b) {
                }
            }
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                j71 j71Var = ((v71) arrayList2.get(i3)).c;
                ((v71) arrayList2.get(i3)).c.F();
            }
            if (poaVar == null) {
                poaVar.s();
                return;
            }
            return;
        }
        umcVar.E(poaVar == null);
        while (i3 < arrayList2.size()) {
        }
        if (poaVar == null) {
        }
    }

    public final void e() {
        int i = 0;
        while (true) {
            umc umcVar = this.n;
            if (i >= umcVar.getViewPages().length) {
                return;
            }
            ra9 a = a(umcVar.getViewPages()[i]);
            if (a != null) {
                hl.W3(a);
            }
            i++;
        }
    }

    public ra9 getListView() {
        return a(this.n.getCurrentView());
    }

    public umc getViewPager() {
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

    public void setCacheModel(e71 e71Var) {
        this.h = e71Var;
        d();
    }

    public void setDelegate(m71 m71Var) {
        this.G = m71Var;
    }

    public void setTargetTabsPosition(int i) {
        this.y = i;
    }

    @Override // qrb
    public final void updateColors() {
        try {
            this.a.a(xrb.w0(null, xrb.y8, false));
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
