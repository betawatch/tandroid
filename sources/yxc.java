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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class yxc extends e {
    public final String[] a;
    public final int[] b;
    public final boc c;
    public final ArrayList d;
    public ScrollView e;
    public ImageView f;
    public c61 h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public yxc(ArrayList arrayList, boc bocVar) {
        super(null);
        this.b = new int[3];
        this.d = new ArrayList();
        int i = 0;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.a = strArr;
        if (strArr.length != 12 && strArr.length != 24) {
            no5.i("Expected a 12- or 24-word recovery phrase");
            throw null;
        }
        this.c = bocVar;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < this.a.length; i2 = te4.g(i2, i2, 1, arrayList2)) {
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
            z2 &= !((eyc) obj).getWord().isEmpty();
        }
        this.h.setVisibility(z2 ? 0 : 4);
        c61 c61Var = this.h;
        if (z2 && !this.y) {
            z = true;
        }
        c61Var.setEnabled(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 0;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        rpa rpaVar = new rpa(context, null);
        rpaVar.setDelegate(new xw0(this, (byte) 3));
        asb.h(brb.d6, this.resourceProvider, rpaVar);
        this.fragmentView = rpaVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        this.e.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        this.e.setPadding(0, hm.L(96.0f), 0, 0);
        rpaVar.addView(this.e, dve.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(hm.L(36.0f), 0, hm.L(36.0f), hm.L(24.0f));
        linearLayout.setClipToPadding(false);
        this.e.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.f;
        int i = brb.G6;
        asb.s(imageView2, i, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.f.setImageResource(R.drawable.ic_ab_close);
        ImageView imageView3 = this.f;
        int i2 = brb.i6;
        asb.R(imageView3, brb.f0(brb.v0(i2, this.resourceProvider), 3, -1), null, asb.M(i2), this.resourceProvider);
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: xxc
            public final /* synthetic */ yxc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                yxc yxcVar = this.b;
                switch (b3) {
                    case 0:
                        yxcVar.finishFragment();
                        break;
                    default:
                        int[] iArr = yxcVar.b;
                        ArrayList arrayList = yxcVar.d;
                        if (!yxcVar.y && arrayList.size() == iArr.length) {
                            boolean z = f21.a;
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = arrayList.get(i3);
                                i3++;
                                if (((eyc) obj).getWord().isEmpty()) {
                                    break;
                                }
                            }
                            boolean z2 = true;
                            for (int i4 = 0; i4 < iArr.length; i4++) {
                                eyc eycVar = (eyc) arrayList.get(i4);
                                boolean equalsIgnoreCase = yxcVar.a[iArr[i4]].equalsIgnoreCase(eycVar.getWord());
                                if (!equalsIgnoreCase && eycVar.w) {
                                    hm.B3(eycVar);
                                }
                                eycVar.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                yxcVar.y = true;
                                yxcVar.Z();
                                hm.t1(yxcVar.fragmentView);
                                boc bocVar = yxcVar.c;
                                if (bocVar != null) {
                                    bocVar.run();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        rpaVar.addView(this.f, dve.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        df0 df0Var = new df0(context);
        df0Var.setAspectFit(true);
        df0Var.getImageReceiver().d = hm.t0();
        iu6.d0(hm.t0()).f2(df0Var, "RestrictedEmoji", "👨\u200d🏫", "100_100");
        df0Var.getImageReceiver().N(1);
        linearLayout.addView(df0Var, dve.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hm.o());
        textView.setGravity(1);
        um8.x(textView, i, this.resourceProvider, null, 2131742604);
        TextView m = um8.m(linearLayout, textView, dve.t(-1, -2, 1, 32, 0, 32, 10), context);
        m.setTextSize(1, 14.0f);
        m.setGravity(1);
        asb.X(m, brb.z6, this.resourceProvider);
        int[] iArr = this.b;
        mk9.r(null, null, 2131742603, new Object[]{Integer.valueOf(iArr[0] + 1), Integer.valueOf(iArr[1] + 1), Integer.valueOf(iArr[2] + 1)}, m);
        linearLayout.addView(m, dve.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        linearLayout2.setClipChildren(false);
        linearLayout.addView(linearLayout2, dve.t(-1, -2, 1, 0, 16, 0, 0));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            arrayList.add(((eyc) obj).getWord());
        }
        arrayList2.clear();
        int i4 = 0;
        while (i4 < iArr.length) {
            eyc eycVar = new eyc(iArr[i4], this.resourceProvider, context, false);
            if (i4 < arrayList.size()) {
                eycVar.setText((String) arrayList.get(i4));
            }
            eycVar.setOnTextChangedListener(new boc(this, (byte) 18));
            eycVar.setOnNextListener(new qsc((Object) this, i4, (Object) eycVar, (byte) 4));
            linearLayout2.addView(eycVar, dve.t(-1, 50, 1, 0, i4 == 0 ? 0 : 12, 0, 0));
            arrayList2.add(eycVar);
            i4++;
        }
        linearLayout.addView(new View(context), dve.l(1.0f, -1, 0));
        c61 c61Var = new c61(this.resourceProvider, context, true);
        this.h = c61Var;
        c61Var.f();
        this.h.setText(nd6.M0(2131742773, null));
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: xxc
            public final /* synthetic */ yxc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                yxc yxcVar = this.b;
                switch (b3) {
                    case 0:
                        yxcVar.finishFragment();
                        break;
                    default:
                        int[] iArr2 = yxcVar.b;
                        ArrayList arrayList3 = yxcVar.d;
                        if (!yxcVar.y && arrayList3.size() == iArr2.length) {
                            boolean z = f21.a;
                            int size2 = arrayList3.size();
                            int i32 = 0;
                            while (i32 < size2) {
                                Object obj2 = arrayList3.get(i32);
                                i32++;
                                if (((eyc) obj2).getWord().isEmpty()) {
                                    break;
                                }
                            }
                            boolean z2 = true;
                            for (int i42 = 0; i42 < iArr2.length; i42++) {
                                eyc eycVar2 = (eyc) arrayList3.get(i42);
                                boolean equalsIgnoreCase = yxcVar.a[iArr2[i42]].equalsIgnoreCase(eycVar2.getWord());
                                if (!equalsIgnoreCase && eycVar2.w) {
                                    hm.B3(eycVar2);
                                }
                                eycVar2.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                yxcVar.y = true;
                                yxcVar.Z();
                                hm.t1(yxcVar.fragmentView);
                                boc bocVar = yxcVar.c;
                                if (bocVar != null) {
                                    bocVar.run();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(this.h, dve.t(-1, 48, 1, 0, 24, 0, 0));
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
            scrollView.setPadding(i, hm.L(96.0f) + i2, i3, i4 + this.n);
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = hm.L(4.0f) + i;
            layoutParams.topMargin = hm.L(12.0f) + i2;
            this.f.setLayoutParams(layoutParams);
        }
    }
}
