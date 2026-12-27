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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class x1f extends e {
    public final String[] a;
    public final int[] b;
    public final mre c;
    public final ArrayList d;
    public ScrollView e;
    public ImageView f;
    public z71 h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public x1f(ArrayList arrayList, mre mreVar) {
        super(null);
        this.b = new int[3];
        this.d = new ArrayList();
        int i = 0;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.a = strArr;
        if (strArr.length != 12 && strArr.length != 24) {
            po6.j("Expected a 12- or 24-word recovery phrase");
            throw null;
        }
        this.c = mreVar;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < this.a.length; i2 = qz6.f(i2, i2, 1, arrayList2)) {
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
        b6b b6bVar = new b6b(context, null);
        b6bVar.setDelegate(new oy0(this, (byte) 3));
        qsd.h(ord.X5, this.resourceProvider, b6bVar);
        this.fragmentView = b6bVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        this.e.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        this.e.setPadding(0, an.M(96.0f), 0, 0);
        b6bVar.addView(this.e, tzg.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(an.M(36.0f), 0, an.M(36.0f), an.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.e.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.f;
        int i = ord.A6;
        qsd.s(imageView2, i, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.f.setImageResource(R.drawable.ic_ab_close);
        ImageView imageView3 = this.f;
        int i2 = ord.c6;
        qsd.R(imageView3, ord.d0(ord.u0(i2, this.resourceProvider), 3, -1), null, qsd.M(i2), this.resourceProvider);
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: w1f
            public final /* synthetic */ x1f b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                x1f x1fVar = this.b;
                switch (b3) {
                    case 0:
                        x1fVar.finishFragment();
                        break;
                    default:
                        int[] iArr = x1fVar.b;
                        ArrayList arrayList = x1fVar.d;
                        if (!x1fVar.y && arrayList.size() == iArr.length) {
                            boolean z = a41.a;
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = arrayList.get(i3);
                                i3++;
                                if (((e2f) obj).getWord().isEmpty()) {
                                    break;
                                }
                            }
                            boolean z2 = true;
                            for (int i4 = 0; i4 < iArr.length; i4++) {
                                e2f e2fVar = (e2f) arrayList.get(i4);
                                boolean equalsIgnoreCase = x1fVar.a[iArr[i4]].equalsIgnoreCase(e2fVar.getWord());
                                if (!equalsIgnoreCase && e2fVar.w) {
                                    an.G3(e2fVar);
                                }
                                e2fVar.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                x1fVar.y = true;
                                x1fVar.h0();
                                an.x1(x1fVar.fragmentView);
                                mre mreVar = x1fVar.c;
                                if (mreVar != null) {
                                    mreVar.run();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        b6bVar.addView(this.f, tzg.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        vg0 vg0Var = new vg0(context);
        vg0Var.setAspectFit(true);
        vg0Var.getImageReceiver().d = an.u0();
        q57.e0(an.u0()).g2(vg0Var, "RestrictedEmoji", "👨\u200d🏫", "100_100");
        vg0Var.getImageReceiver().M(1);
        linearLayout.addView(vg0Var, tzg.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        textView.setGravity(1);
        g19.y(textView, i, this.resourceProvider, null, 2131742365);
        TextView l = de9.l(linearLayout, textView, tzg.t(-1, -2, 1, 32, 0, 32, 10), context);
        l.setTextSize(1, 14.0f);
        l.setGravity(1);
        qsd.X(l, ord.t6, this.resourceProvider);
        int[] iArr = this.b;
        de9.q(null, null, 2131742364, new Object[]{Integer.valueOf(iArr[0] + 1), Integer.valueOf(iArr[1] + 1), Integer.valueOf(iArr[2] + 1)}, l);
        linearLayout.addView(l, tzg.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        linearLayout2.setClipChildren(false);
        linearLayout.addView(linearLayout2, tzg.t(-1, -2, 1, 0, 16, 0, 0));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            arrayList.add(((e2f) obj).getWord());
        }
        arrayList2.clear();
        int i4 = 0;
        while (i4 < iArr.length) {
            e2f e2fVar = new e2f(iArr[i4], this.resourceProvider, context, false);
            if (i4 < arrayList.size()) {
                e2fVar.setText((String) arrayList.get(i4));
            }
            e2fVar.setOnTextChangedListener(new mre(this, (byte) 20));
            e2fVar.setOnNextListener(new uud(this, i4, e2fVar, (byte) 11));
            linearLayout2.addView(e2fVar, tzg.t(-1, 50, 1, 0, i4 == 0 ? 0 : 12, 0, 0));
            arrayList2.add(e2fVar);
            i4++;
        }
        linearLayout.addView(new View(context), tzg.l(1.0f, -1, 0));
        z71 z71Var = new z71(this.resourceProvider, context, true);
        this.h = z71Var;
        z71Var.f();
        this.h.setText(qo6.M0(2131742597, null));
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: w1f
            public final /* synthetic */ x1f b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                x1f x1fVar = this.b;
                switch (b3) {
                    case 0:
                        x1fVar.finishFragment();
                        break;
                    default:
                        int[] iArr2 = x1fVar.b;
                        ArrayList arrayList3 = x1fVar.d;
                        if (!x1fVar.y && arrayList3.size() == iArr2.length) {
                            boolean z = a41.a;
                            int size2 = arrayList3.size();
                            int i32 = 0;
                            while (i32 < size2) {
                                Object obj2 = arrayList3.get(i32);
                                i32++;
                                if (((e2f) obj2).getWord().isEmpty()) {
                                    break;
                                }
                            }
                            boolean z2 = true;
                            for (int i42 = 0; i42 < iArr2.length; i42++) {
                                e2f e2fVar2 = (e2f) arrayList3.get(i42);
                                boolean equalsIgnoreCase = x1fVar.a[iArr2[i42]].equalsIgnoreCase(e2fVar2.getWord());
                                if (!equalsIgnoreCase && e2fVar2.w) {
                                    an.G3(e2fVar2);
                                }
                                e2fVar2.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                x1fVar.y = true;
                                x1fVar.h0();
                                an.x1(x1fVar.fragmentView);
                                mre mreVar = x1fVar.c;
                                if (mreVar != null) {
                                    mreVar.run();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(this.h, tzg.t(-1, 48, 1, 0, 24, 0, 0));
        h0();
        return this.fragmentView;
    }

    public final void h0() {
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
            z2 &= !((e2f) obj).getWord().isEmpty();
        }
        this.h.setVisibility(z2 ? 0 : 4);
        z71 z71Var = this.h;
        if (z2 && !this.y) {
            z = true;
        }
        z71Var.setEnabled(z);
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
            scrollView.setPadding(i, an.M(96.0f) + i2, i3, i4 + this.n);
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = an.M(4.0f) + i;
            layoutParams.topMargin = an.M(12.0f) + i2;
            this.f.setLayoutParams(layoutParams);
        }
    }
}
