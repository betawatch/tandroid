// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class y1g extends e {
    public byte a;
    public mzf b;
    public LinearLayout c;
    public e61 d;
    public ImageView e;
    public ScrollView f;
    public x76 h;
    public int n;
    public boolean r;
    public byte[] s;
    public final ArrayList w;

    public y1g() {
        super(null);
        this.a = (byte) 12;
        this.w = new ArrayList();
    }

    public static SpannableStringBuilder g0(String str) {
        if (str == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < str.length(); i3++) {
            if (i3 > 0 && i3 % 4 == 0) {
                int i4 = i3 % 24;
                spannableStringBuilder.append(i4 == 0 ? '\n' : ' ');
                if (i4 == 0) {
                    i2++;
                }
                i = spannableStringBuilder.length();
            }
            spannableStringBuilder.append(str.charAt(i3));
            if (i3 % 4 == 3) {
                int i5 = i2 + 1;
                if (i2 % 2 == 1) {
                    am amVar = new am(false);
                    amVar.b = jq7.U2;
                    spannableStringBuilder.setSpan(amVar, i, spannableStringBuilder.length(), 33);
                }
                i = spannableStringBuilder.length();
                i2 = i5;
            }
        }
        return spannableStringBuilder;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 0;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        gla glaVar = new gla(context, null);
        this.fragmentView = glaVar;
        fwe.h(eve.X5, this.resourceProvider, glaVar);
        ScrollView scrollView = new ScrollView(context);
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.setClipToPadding(false);
        scrollView.setPadding(0, pm.M(96.0f), 0, 0);
        this.f = scrollView;
        scrollView.addOnLayoutChangeListener(new fl1(this, (byte) 15));
        ((FrameLayout) this.fragmentView).addView(scrollView, f2i.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(pm.M(36.0f), 0, pm.M(36.0f), pm.M(24.0f));
        linearLayout.setClipToPadding(false);
        scrollView.addView(linearLayout, f2i.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.e;
        int i = eve.A6;
        fwe.s(imageView2, i, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.e.setImageResource(R.drawable.ic_ab_close);
        ImageView imageView3 = this.e;
        int i2 = eve.c6;
        fwe.R(imageView3, eve.d0(eve.u0(i2, this.resourceProvider), 3, -1), null, fwe.M(i2), this.resourceProvider);
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: v1g
            public final /* synthetic */ y1g b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                y1g y1gVar = this.b;
                switch (b3) {
                    case 0:
                        y1gVar.finishFragment();
                        break;
                    default:
                        y1gVar.i0();
                        break;
                }
            }
        });
        ((FrameLayout) this.fragmentView).addView(this.e, f2i.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        vf0 vf0Var = new vf0(context);
        vf0Var.setAspectFit(true);
        vf0Var.getImageReceiver().d = pm.u0();
        ut6.e0(pm.u0()).g2(vf0Var, "RestrictedEmoji", "📝", "100_100");
        vf0Var.getImageReceiver().M(1);
        linearLayout.addView(vf0Var, f2i.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(1);
        fwe.X(textView, i, this.resourceProvider);
        textView.setText(md6.M0(this.s != null ? 2131742347 : 2131742438, null));
        linearLayout.addView(textView, f2i.t(-1, -2, 1, 32, 0, 32, 10));
        x76 x76Var = new x76(context, null);
        this.h = x76Var;
        x76Var.setTextSize(1, 14.0f);
        this.h.setGravity(1);
        fwe.X(this.h, eve.t6, this.resourceProvider);
        fwe.G(this.h, eve.Rc, this.resourceProvider);
        byte[] bArr = this.s;
        x76 x76Var2 = this.h;
        if (bArr != null) {
            x76Var2.setText(pm.S2(md6.M0(2131742469, null), -1, 0, new w1g(this, b), null));
        } else {
            x76Var2.setText(md6.V(null, null, 2131742434, 12));
        }
        linearLayout.addView(this.h, f2i.t(-1, -2, 1, 32, 0, 32, 8));
        mzf mzfVar = new mzf(context, new CharSequence[]{md6.G(12, "WalletPhraseWords", new Object[0]), md6.G(24, "WalletPhraseWords", new Object[0])}, new owf(this, (byte) 2), this.resourceProvider);
        this.b = mzfVar;
        mzfVar.e = true;
        mzfVar.updateColors();
        this.b.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        this.b.setClipToPadding(false);
        linearLayout.addView(this.b, f2i.t(-1, -2, 1, 0, 0, 0, 4));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.c = linearLayout2;
        linearLayout2.setOrientation(1);
        this.c.setGravity(1);
        this.c.setClipChildren(false);
        linearLayout.addView(this.c, f2i.t(-1, -2, 1, 0, 16, 0, 0));
        e61 e61Var = new e61(this.resourceProvider, context, true);
        this.d = e61Var;
        e61Var.f();
        this.d.setText(md6.M0(2131742437, null));
        this.d.setEnabled(false);
        this.d.setOnClickListener(new View.OnClickListener(this) { // from class: v1g
            public final /* synthetic */ y1g b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                y1g y1gVar = this.b;
                switch (b3) {
                    case 0:
                        y1gVar.finishFragment();
                        break;
                    default:
                        y1gVar.i0();
                        break;
                }
            }
        });
        linearLayout.addView(this.d, f2i.t(-1, 48, 1, 0, 24, 0, 0));
        e0(context);
        j0();
        return this.fragmentView;
    }

    public final void e0(Context context) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(((a4g) obj).getWord());
        }
        this.c.removeAllViews();
        arrayList2.clear();
        int i2 = 0;
        while (i2 < this.a) {
            byte b = 1;
            a4g a4gVar = new a4g(i2, this.resourceProvider, context, i2 == 0);
            a4gVar.setOnTextChangedListener(new w1g(this, b));
            byte b2 = 9;
            a4gVar.setOnPasteListener(new aaf(this, i2, b2));
            a4gVar.setOnNextListener(new m0f(this, i2, a4gVar, b2));
            this.c.addView(a4gVar, f2i.t(-1, 50, 1, 0, i2 == 0 ? 0 : 12, 0, 0));
            arrayList2.add(a4gVar);
            i2++;
        }
        for (int i3 = 0; i3 < arrayList.size() && i3 < arrayList2.size(); i3++) {
            if (!((String) arrayList.get(i3)).isEmpty()) {
                ((a4g) arrayList2.get(i3)).setText((String) arrayList.get(i3));
            }
        }
    }

    public final void h0(String str, c cVar, e eVar, String str2) {
        this.d.setLoading(false);
        if ("WRONG_CONTRACT".equalsIgnoreCase(str2) || "INVALID_PHRASE".equalsIgnoreCase(str2)) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = md6.M0(2131742426, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = md6.M0(2131742425, null);
            b50.v(null, 2131742406, alertDialog$Builder, null);
            return;
        }
        if (str2 != null) {
            d41.b0(this).g0(str2, false);
            return;
        }
        if (this.r && !TextUtils.isEmpty(str) && !TextUtils.equals(str, cVar.A())) {
            new p65(this.currentAccount, getParentActivity(), str).C();
        }
        pm.i3(new nsf(this, eVar, (byte) 27), 300L);
    }

    /* JADX WARN: Finally extract failed */
    public final void i0() {
        byte[] bArr;
        String str;
        FrameLayout frameLayout;
        if (this.d.U) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(((a4g) obj).getWord().toLowerCase().trim());
        }
        int max = Math.max(0, arrayList.size() - 1);
        ArrayList arrayList3 = new ArrayList();
        try {
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                arrayList3.add(((String) obj2).getBytes(StandardCharsets.UTF_8));
                long length = max + r8.length;
                max = (int) length;
                if (length != max) {
                    throw new ArithmeticException();
                }
            }
            byte[] bArr2 = new byte[max];
            int i3 = 0;
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                try {
                    if (i4 > 0) {
                        bArr2[i3] = 32;
                        i3++;
                    }
                    byte[] bArr3 = (byte[]) arrayList3.get(i4);
                    System.arraycopy(bArr3, 0, bArr2, i3, bArr3.length);
                    i3 += bArr3.length;
                } finally {
                    Arrays.fill(bArr2, (byte) 0);
                }
            }
            z55 z55Var = new z55(bArr2);
            try {
                this.d.setLoading(true);
                if (this.s != null) {
                    try {
                        bArr = WalletEngine2.secretPhraseToPublicKey(z55Var);
                    } catch (Exception e) {
                        xc4.g(e, true);
                        bArr = null;
                    }
                    if (bArr == null) {
                        this.d.setLoading(false);
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = md6.M0(2131742426, null);
                        bfVar.X = md6.M0(2131742425, null);
                        alertDialog$Builder.j(md6.M0(2131742406, null), null);
                        alertDialog$Builder.o();
                    } else if (Arrays.equals(bArr, this.s)) {
                        c F = c.F(this.currentAccount);
                        F.c.q(yhf.h(this.currentAccount).e(), bArr, z55Var, new x1g(this, F, (byte) 0));
                    } else {
                        try {
                            str = WalletEngine2.secretPhraseToAddress(z55Var);
                        } catch (Exception e2) {
                            xc4.g(e2, true);
                            str = null;
                        }
                        if (TextUtils.isEmpty(str)) {
                            frameLayout = null;
                        } else {
                            frameLayout = new FrameLayout(getParentActivity());
                            TextView textView = new TextView(getParentActivity());
                            textView.setTextSize(1, 14.0f);
                            fwe.X(textView, eve.A6, this.resourceProvider);
                            textView.setText(g0(str));
                            textView.setPadding(pm.M(10.0f), pm.M(12.0f), pm.M(10.0f), pm.M(12.0f));
                            textView.setTypeface(pm.r1("fonts/rmono.ttf"));
                            int M = pm.M(10.0f);
                            int i5 = eve.U6;
                            ShapeDrawable Z = eve.Z(M, eve.u0(i5, this.resourceProvider));
                            bwe M2 = fwe.M(i5);
                            ave aveVar = this.resourceProvider;
                            textView.setBackground(Z);
                            fwe.j(textView, Z, M2, null, aveVar);
                            textView.setGravity(17);
                            frameLayout.addView(textView, f2i.d(-1, -2.0f, 7, 16.0f, 0.0f, 16.0f, 0.0f));
                        }
                        this.d.setLoading(false);
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                        bf bfVar2 = alertDialog$Builder2.a;
                        bfVar2.V = md6.M0(2131742204, null);
                        bfVar2.X = md6.M0(2131742203, null);
                        alertDialog$Builder2.n(frameLayout);
                        alertDialog$Builder2.j(md6.M0(2131747363, null), null);
                        alertDialog$Builder2.o();
                    }
                } else {
                    this.d.setLoading(true);
                    c F2 = c.F(this.currentAccount);
                    e eVar = null;
                    String A = F2.A();
                    if (getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
                        eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
                    }
                    F2.M(false, true, z55Var, new mv0((Object) this, A, (Object) F2, (Object) eVar, (byte) 25));
                }
                z55Var.close();
            } catch (Throwable th) {
                try {
                    z55Var.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } finally {
            int size3 = arrayList3.size();
            int i6 = 0;
            while (i6 < size3) {
                Object obj3 = arrayList3.get(i6);
                i6++;
                Arrays.fill((byte[]) obj3, (byte) 0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        ArrayList arrayList = this.w;
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                z = true;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            if (((a4g) obj).getWord().isEmpty()) {
                break;
            }
        }
        this.d.setEnabled(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        FrameLayout.LayoutParams layoutParams;
        ScrollView scrollView = this.f;
        if (scrollView != null) {
            scrollView.setPadding(i, pm.M(96.0f) + i2, i3, 0);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
            int max = Math.max(i4, this.n);
            if (layoutParams2.bottomMargin != max) {
                layoutParams2.bottomMargin = max;
                this.f.setLayoutParams(layoutParams2);
            }
        }
        ImageView imageView = this.e;
        if (imageView == null || (layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams()) == null) {
            return;
        }
        layoutParams.topMargin = pm.M(12.0f) + i2;
        this.e.setLayoutParams(layoutParams);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final mbg onInsetsInternal(View view, mbg mbgVar) {
        this.n = mbgVar.a.f(8).d;
        return super.onInsetsInternal(view, mbgVar);
    }
}
