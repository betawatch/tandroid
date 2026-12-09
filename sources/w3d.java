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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class w3d extends e {
    public final String[] a;
    public final int[] b;
    public final e2d c;
    public final ArrayList d;
    public ScrollView e;
    public ImageView f;
    public l61 h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public w3d(ArrayList arrayList, e2d e2dVar) {
        super(null);
        this.b = new int[3];
        this.d = new ArrayList();
        int i = 0;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.a = strArr;
        if (strArr.length != 12 && strArr.length != 24) {
            jh6.j("Expected a 12- or 24-word recovery phrase");
            throw null;
        }
        this.c = e2dVar;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < this.a.length; i2 = bh4.g(i2, i2, 1, arrayList2)) {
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

    public final void Z() {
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
            z2 &= !((d4d) obj).getWord().isEmpty();
        }
        this.h.setVisibility(z2 ? 0 : 4);
        l61 l61Var = this.h;
        if (z2 && !this.y) {
            z = true;
        }
        l61Var.setEnabled(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 0;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        hva hvaVar = new hva(context, null);
        hvaVar.setDelegate(new gx0(this, (byte) 3));
        lxb.h(nwb.d6, this.resourceProvider, hvaVar);
        this.fragmentView = hvaVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        this.e.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        this.e.setPadding(0, bm.M(96.0f), 0, 0);
        hvaVar.addView(this.e, k1f.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(bm.M(36.0f), 0, bm.M(36.0f), bm.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.e.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.f;
        int i = nwb.G6;
        lxb.s(imageView2, i, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.f.setImageResource(R.drawable.ic_ab_close);
        ImageView imageView3 = this.f;
        int i2 = nwb.i6;
        lxb.R(imageView3, nwb.f0(nwb.w0(i2, this.resourceProvider), 3, -1), null, lxb.M(i2), this.resourceProvider);
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: v3d
            public final /* synthetic */ w3d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                w3d w3dVar = this.b;
                switch (b3) {
                    case 0:
                        w3dVar.finishFragment();
                        break;
                    default:
                        int[] iArr = w3dVar.b;
                        ArrayList arrayList = w3dVar.d;
                        if (!w3dVar.y && arrayList.size() == iArr.length) {
                            boolean z = o21.a;
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = arrayList.get(i3);
                                i3++;
                                if (((d4d) obj).getWord().isEmpty()) {
                                    break;
                                }
                            }
                            boolean z2 = true;
                            for (int i4 = 0; i4 < iArr.length; i4++) {
                                d4d d4dVar = (d4d) arrayList.get(i4);
                                boolean equalsIgnoreCase = w3dVar.a[iArr[i4]].equalsIgnoreCase(d4dVar.getWord());
                                if (!equalsIgnoreCase && d4dVar.w) {
                                    bm.E3(d4dVar);
                                }
                                d4dVar.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                w3dVar.y = true;
                                w3dVar.Z();
                                bm.w1(w3dVar.fragmentView);
                                e2d e2dVar = w3dVar.c;
                                if (e2dVar != null) {
                                    e2dVar.run();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        hvaVar.addView(this.f, k1f.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        lf0 lf0Var = new lf0(context);
        lf0Var.setAspectFit(true);
        lf0Var.getImageReceiver().d = bm.u0();
        dy6.d0(bm.u0()).f2(lf0Var, "RestrictedEmoji", "👨\u200d🏫", "100_100");
        lf0Var.getImageReceiver().N(1);
        linearLayout.addView(lf0Var, k1f.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(1);
        js8.x(textView, i, this.resourceProvider, null, 2131742510);
        TextView m = js8.m(linearLayout, textView, k1f.t(-1, -2, 1, 32, 0, 32, 10), context);
        m.setTextSize(1, 14.0f);
        m.setGravity(1);
        lxb.X(m, nwb.z6, this.resourceProvider);
        int[] iArr = this.b;
        op9.r(null, null, 2131742509, new Object[]{Integer.valueOf(iArr[0] + 1), Integer.valueOf(iArr[1] + 1), Integer.valueOf(iArr[2] + 1)}, m);
        linearLayout.addView(m, k1f.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        linearLayout2.setClipChildren(false);
        linearLayout.addView(linearLayout2, k1f.t(-1, -2, 1, 0, 16, 0, 0));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            arrayList.add(((d4d) obj).getWord());
        }
        arrayList2.clear();
        int i4 = 0;
        while (i4 < iArr.length) {
            d4d d4dVar = new d4d(iArr[i4], this.resourceProvider, context, false);
            if (i4 < arrayList.size()) {
                d4dVar.setText((String) arrayList.get(i4));
            }
            d4dVar.setOnTextChangedListener(new e2d(this, (byte) 3));
            d4dVar.setOnNextListener(new u1c(this, i4, d4dVar, (byte) 7));
            linearLayout2.addView(d4dVar, k1f.t(-1, 50, 1, 0, i4 == 0 ? 0 : 12, 0, 0));
            arrayList2.add(d4dVar);
            i4++;
        }
        linearLayout.addView(new View(context), k1f.l(1.0f, -1, 0));
        l61 l61Var = new l61(this.resourceProvider, context, true);
        this.h = l61Var;
        l61Var.f();
        this.h.setText(kh6.M0(2131742738, null));
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: v3d
            public final /* synthetic */ w3d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                w3d w3dVar = this.b;
                switch (b3) {
                    case 0:
                        w3dVar.finishFragment();
                        break;
                    default:
                        int[] iArr2 = w3dVar.b;
                        ArrayList arrayList3 = w3dVar.d;
                        if (!w3dVar.y && arrayList3.size() == iArr2.length) {
                            boolean z = o21.a;
                            int size2 = arrayList3.size();
                            int i32 = 0;
                            while (i32 < size2) {
                                Object obj2 = arrayList3.get(i32);
                                i32++;
                                if (((d4d) obj2).getWord().isEmpty()) {
                                    break;
                                }
                            }
                            boolean z2 = true;
                            for (int i42 = 0; i42 < iArr2.length; i42++) {
                                d4d d4dVar2 = (d4d) arrayList3.get(i42);
                                boolean equalsIgnoreCase = w3dVar.a[iArr2[i42]].equalsIgnoreCase(d4dVar2.getWord());
                                if (!equalsIgnoreCase && d4dVar2.w) {
                                    bm.E3(d4dVar2);
                                }
                                d4dVar2.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                w3dVar.y = true;
                                w3dVar.Z();
                                bm.w1(w3dVar.fragmentView);
                                e2d e2dVar = w3dVar.c;
                                if (e2dVar != null) {
                                    e2dVar.run();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(this.h, k1f.t(-1, 48, 1, 0, 24, 0, 0));
        Z();
        return this.fragmentView;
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
            scrollView.setPadding(i, bm.M(96.0f) + i2, i3, i4 + this.n);
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = bm.M(4.0f) + i;
            layoutParams.topMargin = bm.M(12.0f) + i2;
            this.f.setLayoutParams(layoutParams);
        }
    }
}
