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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class v81 extends FrameLayout implements evb, qp7 {
    public static final /* synthetic */ int H = 0;
    public boolean E;
    public final gb F;
    public k81 G;
    public final ee0 a;
    public final ArrayList b;
    public final FrameLayout c;
    public final lqc d;
    public final e e;
    public final ArrayList f;
    public c81 h;
    public final mqc n;
    public final t81[] r;
    public j81 s;
    public int w;
    public final tra x;
    public int y;

    public v81(Context context, e eVar, n25 n25Var, tra traVar) {
        super(context);
        this.b = new ArrayList();
        this.f = new ArrayList();
        t81[] t81VarArr = new t81[5];
        this.r = t81VarArr;
        final byte b = 1;
        this.F = new gb(this, b);
        this.e = eVar;
        this.x = traVar;
        if (traVar != null) {
            setClipChildren(false);
            setClipToPadding(false);
        }
        t81VarArr[0] = new t81(ag6.M0(2131750753, null), 0, new l81(this));
        t81VarArr[1] = new t81(ag6.M0(2131748394, null), 1, new q81(this));
        t81VarArr[2] = new t81(ag6.M0(2131745086, null), 2, new n81(this));
        t81VarArr[3] = new t81(ag6.M0(2131748062, null), 3, new s81(this));
        int i = 0;
        while (true) {
            t81[] t81VarArr2 = this.r;
            if (i >= t81VarArr2.length) {
                break;
            }
            t81 t81Var = t81VarArr2[i];
            if (t81Var != null) {
                this.f.add(i, t81Var);
            }
            i++;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        mqc mqcVar = traVar == null ? new mqc(getContext(), null) : new wd9(context, eVar.getResourceProvider(), traVar);
        this.n = mqcVar;
        mqcVar.setAllowDisallowInterceptTouch(false);
        if (n25Var != null) {
            n25Var.c(mqcVar);
        }
        addView(mqcVar, j0f.d(-1, -1.0f, 48, 0.0f, (n25Var == null && traVar == null) ? 48.0f : 0.0f, 0.0f, 0.0f));
        lqc k = mqcVar.k(n25Var != null ? -2 : 3, true);
        this.d = k;
        frameLayout.addView(k, j0f.c(48.0f, -1));
        if (n25Var != null) {
            frameLayout.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
        }
        addView(frameLayout, j0f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        mqcVar.setAdapter(new g81(this, context, n25Var, eVar, traVar));
        LinearLayout linearLayout = new LinearLayout(context);
        jwb.h(lvb.d6, null, linearLayout);
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        addView(linearLayout, j0f.c(48.0f, -1));
        pl.V3(linearLayout, false, 1.0f, true, false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ee0 ee0Var = new ee0(true);
        this.a = ee0Var;
        imageView.setImageDrawable(ee0Var);
        int i2 = lvb.y8;
        ee0Var.a(lvb.w0(null, i2, false));
        int i3 = lvb.z8;
        fg0 f0 = lvb.f0(lvb.w0(null, i3, false), 1, -1);
        fwb M = jwb.M(i3);
        imageView.setBackground(f0);
        jwb.j(imageView, f0, null, M, null);
        imageView.setContentDescription(ag6.M0(2131751998, null));
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(pl.M(54.0f), -1));
        this.b.add(imageView);
        final byte b2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: d81
            public final /* synthetic */ v81 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                v81 v81Var = this.b;
                switch (b3) {
                    case 0:
                        v81Var.G.G();
                        break;
                    default:
                        v81Var.G.clear();
                        break;
                }
            }
        });
        vn vnVar = new vn(context, true, true, true);
        vnVar.setTextSize(pl.M(18.0f));
        vnVar.setTypeface(pl.o());
        jwb.U(vnVar, i2, null);
        linearLayout.addView(vnVar, j0f.m(1.0f, 0, -1, 18, 0, 0));
        this.b.add(vnVar);
        s7 s7Var = new s7(context, null, lvb.w0(null, i3, false), lvb.w0(null, i2, false), false, null);
        s7Var.setIcon(R.drawable.msg_clear);
        if (s7Var.getBackground() != null) {
            Drawable background = s7Var.getBackground();
            fwb M2 = jwb.M(i3);
            s7Var.setBackground(background);
            jwb.j(s7Var, background, null, M2, null);
        }
        if (s7Var.getIconView() != null) {
            jwb.s(s7Var.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
        }
        s7Var.setContentDescription(ag6.M0(2131751555, null));
        s7Var.setDuplicateParentStateEnabled(false);
        linearLayout.addView(s7Var, new LinearLayout.LayoutParams(pl.M(54.0f), -1));
        this.b.add(s7Var);
        s7Var.setOnClickListener(new View.OnClickListener(this) { // from class: d81
            public final /* synthetic */ v81 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                v81 v81Var = this.b;
                switch (b3) {
                    case 0:
                        v81Var.G.G();
                        break;
                    default:
                        v81Var.G.clear();
                        break;
                }
            }
        });
    }

    public final td9 a(View view) {
        if (view == null) {
            return null;
        }
        return view instanceof u81 ? ((u81) view).a : (td9) view;
    }

    public final void b(b81 b81Var, m81 m81Var) {
        td9 listView = getListView();
        if (m81Var.e == 2) {
            if (!(listView.getAdapter() instanceof n81)) {
                return;
            }
            PhotoViewer r0 = PhotoViewer.r0();
            e eVar = this.e;
            r0.T1(null, eVar, null);
            j81 j81Var = this.s;
            if (j81Var == null) {
                j81Var = new j81(this);
                this.s = j81Var;
            }
            j81Var.a = listView;
            File file = b81Var.a;
            File file2 = b81Var.a;
            String lowerCase = file.getName().toLowerCase();
            if (file.getName().endsWith("mp4") || file.getName().endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif")) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new ws6(0, file2.getPath(), 0, b81Var.d == 1, 0, 0));
                PhotoViewer.r0().o1(arrayList, 0, -1, false, this.s, null);
            } else {
                pl.u2(file2, file2.getName(), null, eVar.getParentActivity(), null, false);
            }
        }
        if (m81Var.e == 3) {
            if (!MediaController.z().H(b81Var.f)) {
                MediaController.z().V(b81Var.f);
            } else if (MediaController.z().G()) {
                MediaController.z().V(b81Var.f);
            } else {
                MediaController.z().U(b81Var.f, true);
            }
        }
    }

    public final void c(o81 o81Var, q81 q81Var, td9 td9Var) {
        ArrayList arrayList = q81Var.e;
        PhotoViewer.r0().T1(null, this.e, null);
        j81 j81Var = this.s;
        if (j81Var == null) {
            j81Var = new j81(this);
            this.s = j81Var;
        }
        j81Var.a = td9Var;
        if (arrayList.indexOf(o81Var) >= 0) {
            PhotoViewer.r0().o1(q81Var.r, arrayList.indexOf(o81Var), -1, false, this.s, null);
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
                t81[] t81VarArr = this.r;
                if (i >= t81VarArr.length) {
                    break;
                }
                t81 t81Var = t81VarArr[i];
                if (t81Var != null) {
                    if (t81Var.b == 0 && !this.h.b.isEmpty()) {
                        arrayList2.add(t81VarArr[i]);
                    } else if (t81VarArr[i].b == 1 && !this.h.d.isEmpty()) {
                        arrayList2.add(t81VarArr[i]);
                    } else if (t81VarArr[i].b == 2 && !this.h.e.isEmpty()) {
                        arrayList2.add(t81VarArr[i]);
                    } else if (t81VarArr[i].b == 3 && !this.h.f.isEmpty()) {
                        arrayList2.add(t81VarArr[i]);
                    } else if (t81VarArr[i].b == 5 && !this.h.g.isEmpty()) {
                        arrayList2.add(t81VarArr[i]);
                    } else if (t81VarArr[i].b == 4 && !this.h.h.isEmpty()) {
                        arrayList2.add(t81VarArr[i]);
                    }
                }
                i++;
            }
        }
        int size = arrayList2.size();
        mqc mqcVar = this.n;
        if (size == 1 && this.h.a) {
            this.d.setVisibility(8);
            ((ViewGroup.MarginLayoutParams) mqcVar.getLayoutParams()).topMargin = 0;
        }
        int size2 = arrayList.size();
        int size3 = arrayList2.size();
        tra traVar = this.x;
        if (size2 == size3) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((t81) arrayList.get(i2)).b == ((t81) arrayList2.get(i2)).b) {
                }
            }
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                h81 h81Var = ((t81) arrayList2.get(i3)).c;
                ((t81) arrayList2.get(i3)).c.F();
            }
            if (traVar == null) {
                traVar.s();
                return;
            }
            return;
        }
        mqcVar.C(traVar == null);
        while (i3 < arrayList2.size()) {
        }
        if (traVar == null) {
        }
    }

    public final void e() {
        int i = 0;
        while (true) {
            mqc mqcVar = this.n;
            if (i >= mqcVar.getViewPages().length) {
                return;
            }
            td9 a = a(mqcVar.getViewPages()[i]);
            if (a != null) {
                pl.X3(a);
            }
            i++;
        }
    }

    public td9 getListView() {
        return a(this.n.getCurrentView());
    }

    public mqc getViewPager() {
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

    public void setCacheModel(c81 c81Var) {
        this.h = c81Var;
        d();
    }

    public void setDelegate(k81 k81Var) {
        this.G = k81Var;
    }

    public void setTargetTabsPosition(int i) {
        this.y = i;
    }

    @Override // evb
    public final void updateColors() {
        try {
            this.a.a(lvb.w0(null, lvb.y8, false));
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
