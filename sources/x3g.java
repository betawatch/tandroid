// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class x3g extends e {
    public final String[] a;
    public final int[] b;
    public final tof c;
    public final ArrayList d;
    public ScrollView e;
    public ImageView f;
    public k61 h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public x3g(ArrayList arrayList, tof tofVar) {
        super(null);
        this.b = new int[3];
        this.d = new ArrayList();
        int i = 0;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.a = strArr;
        if (strArr.length != 12 && strArr.length != 24) {
            qf6.j("Expected a 12- or 24-word recovery phrase");
            throw null;
        }
        this.c = tofVar;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < this.a.length; i2 = zo6.h(i2, i2, 1, arrayList2)) {
        }
        Collections.shuffle(arrayList2);
        while (true) {
            int[] iArr = this.b;
            if (i >= iArr.length) {
                Arrays.sort(iArr);
                return;
            } else {
                iArr[i] = ((Integer) arrayList2.get(i)).intValue();
                i++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 0;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        cqa cqaVar = new cqa(context, null);
        cqaVar.setDelegate(new dx0(this, (byte) 3));
        bwe.h(ave.X5, this.resourceProvider, cqaVar);
        this.fragmentView = cqaVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        this.e.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        this.e.setPadding(0, pm.M(96.0f), 0, 0);
        cqaVar.addView(this.e, g2i.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(pm.M(36.0f), 0, pm.M(36.0f), pm.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.e.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.f;
        int i = ave.A6;
        bwe.s(imageView2, i, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.f.setImageResource(R.drawable.ic_ab_close);
        ImageView imageView3 = this.f;
        int i2 = ave.c6;
        bwe.R(imageView3, ave.d0(ave.u0(i2, this.resourceProvider), 3, -1), null, bwe.M(i2), this.resourceProvider);
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: w3g
            public final /* synthetic */ x3g b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                x3g x3gVar = this.b;
                switch (b3) {
                    case 0:
                        x3gVar.finishFragment();
                        break;
                    default:
                        int[] iArr = x3gVar.b;
                        ArrayList arrayList = x3gVar.d;
                        if (!x3gVar.y && arrayList.size() == iArr.length) {
                            boolean z = n21.a;
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = arrayList.get(i3);
                                i3++;
                                if (((d4g) obj).getWord().isEmpty()) {
                                    break;
                                }
                            }
                            boolean z2 = true;
                            for (int i4 = 0; i4 < iArr.length; i4++) {
                                d4g d4gVar = (d4g) arrayList.get(i4);
                                boolean equalsIgnoreCase = x3gVar.a[iArr[i4]].equalsIgnoreCase(d4gVar.getWord());
                                if (!equalsIgnoreCase && d4gVar.w) {
                                    pm.G3(d4gVar);
                                }
                                d4gVar.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                x3gVar.y = true;
                                x3gVar.e0();
                                pm.x1(x3gVar.fragmentView);
                                tof tofVar = x3gVar.c;
                                if (tofVar != null) {
                                    tofVar.run();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        cqaVar.addView(this.f, g2i.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        wf0 wf0Var = new wf0(context);
        wf0Var.setAspectFit(true);
        wf0Var.getImageReceiver().d = pm.u0();
        cw6.e0(pm.u0()).g2(wf0Var, "RestrictedEmoji", "👨\u200d🏫", "100_100");
        wf0Var.getImageReceiver().M(1);
        linearLayout.addView(wf0Var, g2i.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(1);
        qp8.y(textView, i, this.resourceProvider, null, 2131742328);
        TextView l = dd8.l(linearLayout, textView, g2i.t(-1, -2, 1, 32, 0, 32, 10), context);
        l.setTextSize(1, 14.0f);
        l.setGravity(1);
        bwe.X(l, ave.t6, this.resourceProvider);
        int[] iArr = this.b;
        dd8.p(null, null, 2131742327, new Object[]{Integer.valueOf(iArr[0] + 1), Integer.valueOf(iArr[1] + 1), Integer.valueOf(iArr[2] + 1)}, l);
        linearLayout.addView(l, g2i.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        linearLayout2.setClipChildren(false);
        linearLayout.addView(linearLayout2, g2i.t(-1, -2, 1, 0, 16, 0, 0));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            arrayList.add(((d4g) obj).getWord());
        }
        arrayList2.clear();
        int i4 = 0;
        while (i4 < iArr.length) {
            d4g d4gVar = new d4g(iArr[i4], this.resourceProvider, context, false);
            if (i4 < arrayList.size()) {
                d4gVar.setText((String) arrayList.get(i4));
            }
            d4gVar.setOnTextChangedListener(new tof(this, (byte) 28));
            d4gVar.setOnNextListener(new i0f(this, i4, d4gVar, (byte) 10));
            linearLayout2.addView(d4gVar, g2i.t(-1, 50, 1, 0, i4 == 0 ? 0 : 12, 0, 0));
            arrayList2.add(d4gVar);
            i4++;
        }
        linearLayout.addView(new View(context), g2i.l(1.0f, -1, 0));
        k61 k61Var = new k61(this.resourceProvider, context, true);
        this.h = k61Var;
        k61Var.f();
        this.h.setText(rf6.M0(2131742560, null));
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: w3g
            public final /* synthetic */ x3g b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                x3g x3gVar = this.b;
                switch (b3) {
                    case 0:
                        x3gVar.finishFragment();
                        break;
                    default:
                        int[] iArr2 = x3gVar.b;
                        ArrayList arrayList3 = x3gVar.d;
                        if (!x3gVar.y && arrayList3.size() == iArr2.length) {
                            boolean z = n21.a;
                            int size2 = arrayList3.size();
                            int i32 = 0;
                            while (i32 < size2) {
                                Object obj2 = arrayList3.get(i32);
                                i32++;
                                if (((d4g) obj2).getWord().isEmpty()) {
                                    break;
                                }
                            }
                            boolean z2 = true;
                            for (int i42 = 0; i42 < iArr2.length; i42++) {
                                d4g d4gVar2 = (d4g) arrayList3.get(i42);
                                boolean equalsIgnoreCase = x3gVar.a[iArr2[i42]].equalsIgnoreCase(d4gVar2.getWord());
                                if (!equalsIgnoreCase && d4gVar2.w) {
                                    pm.G3(d4gVar2);
                                }
                                d4gVar2.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                x3gVar.y = true;
                                x3gVar.e0();
                                pm.x1(x3gVar.fragmentView);
                                tof tofVar = x3gVar.c;
                                if (tofVar != null) {
                                    tofVar.run();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(this.h, g2i.t(-1, 48, 1, 0, 24, 0, 0));
        e0();
        return this.fragmentView;
    }

    public final void e0() {
        if (this.h == null) {
            return;
        }
        ArrayList arrayList = this.d;
        boolean z = false;
        boolean z2 = arrayList.size() == this.b.length;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            z2 &= !((d4g) obj).getWord().isEmpty();
        }
        this.h.setVisibility(z2 ? 0 : 4);
        k61 k61Var = this.h;
        if (z2 && !this.y) {
            z = true;
        }
        k61Var.setEnabled(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.r = i;
        this.s = i2;
        this.w = i3;
        this.x = i4;
        ScrollView scrollView = this.e;
        if (scrollView != null) {
            scrollView.setPadding(i, pm.M(96.0f) + i2, i3, i4 + this.n);
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = pm.M(4.0f) + i;
            layoutParams.topMargin = pm.M(12.0f) + i2;
            this.f.setLayoutParams(layoutParams);
        }
    }
}
