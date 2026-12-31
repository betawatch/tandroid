// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.CheckBoxSquare;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class whf extends FrameLayout implements ss7, tue {
    public final wue H;
    public final nd0 I;
    public boolean J;
    public Object K;
    public CharSequence L;
    public CharSequence M;
    public int N;
    public boolean O;
    public String P;
    public String Q;
    public int R;
    public TLRPC.FileLocation S;
    public final int T;
    public int U;
    public int V;
    public boolean W;
    public final jd0 a;
    public final k82 a0;
    public final kpa b;
    public long b0;
    public final kpa c;
    public boolean c0;
    public final ImageView d;
    public boolean d0;
    public final xg2 e;
    public boolean e0;
    public final CheckBoxSquare f;
    public final ImageView h;
    public final TextView n;
    public final TextView r;
    public Drawable s;
    public final cn w;
    public final cn x;
    public ImageView y;

    public whf(int i, int i2, wue wueVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        int i4;
        float f;
        this.T = zhf.w0;
        this.a0 = new k82((ViewGroup) this, (byte) 3);
        this.H = wueVar;
        if (z2) {
            TextView textView = new TextView(context);
            this.r = textView;
            textView.setGravity(17);
            of4.x(textView, ave.Bi, wueVar, 1, 14.0f);
            textView.setBackground(sue.f(ave.xi, 14.0f));
            textView.setText(rf6.M0(2131754479, null));
            textView.setPadding(pm.M(17.0f), 0, pm.M(17.0f), 0);
            boolean z3 = rf6.a0;
            addView(textView, g2i.d(-2, 28.0f, (z3 ? 3 : 5) | 48, z3 ? 14.0f : 0.0f, 15.0f, z3 ? 0.0f : 14.0f, 0.0f));
            i3 = (int) Math.ceil((qp8.e(textView, textView.getPaint()) + pm.M(48.0f)) / pm.p);
        } else {
            i3 = 0;
        }
        this.U = ave.u0(ave.s6, wueVar);
        this.V = ave.u0(ave.Rl, wueVar);
        this.I = new nd0((wue) null);
        jd0 jd0Var = new jd0((byte) 11, context, this);
        this.a = jd0Var;
        jd0Var.setRoundRadius(pm.M(24.0f));
        boolean z4 = rf6.a0;
        addView(jd0Var, g2i.d(46, 46.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : i + 7, 6.0f, z4 ? i + 7 : 0.0f, 0.0f));
        setClipChildren(false);
        kpa kpaVar = new kpa(context);
        this.b = kpaVar;
        bwe.W(kpaVar, ave.A6, wueVar);
        kpaVar.setTypeface(pm.o());
        kpaVar.setTextSize(16);
        kpaVar.setGravity((rf6.a0 ? 5 : 3) | 48);
        boolean z5 = rf6.a0;
        int i5 = (z5 ? 5 : 3) | 48;
        if (z5) {
            i4 = (i2 == 2 ? 18 : 0) + 28 + i3;
        } else {
            i4 = i + 64;
        }
        float f2 = i4;
        if (z5) {
            f = i + 64;
        } else {
            f = (i2 != 2 ? 0 : 18) + 28 + i3;
        }
        addView(kpaVar, g2i.d(-1, 20.0f, i5, f2, 10.0f, f, 0.0f));
        this.w = new cn(pm.M(20.0f), kpaVar);
        this.x = new cn(pm.M(20.0f), kpaVar);
        kpa kpaVar2 = new kpa(context);
        this.c = kpaVar2;
        kpaVar2.setTextSize(15);
        kpaVar2.setGravity((rf6.a0 ? 5 : 3) | 48);
        boolean z6 = rf6.a0;
        addView(kpaVar2, g2i.d(-1, 20.0f, (z6 ? 5 : 3) | 48, z6 ? i3 + 28 : i + 64, 32.0f, z6 ? i + 64 : i3 + 28, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i6 = ave.g6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        bwe.s(imageView, i6, wueVar, mode);
        imageView.setVisibility(8);
        boolean z7 = rf6.a0;
        addView(imageView, g2i.d(-2, -2.0f, (z7 ? 5 : 3) | 16, z7 ? 0.0f : 16.0f, 0.0f, z7 ? 16.0f : 0.0f, 0.0f));
        if (i2 == 2) {
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
            this.f = checkBoxSquare;
            boolean z8 = rf6.a0;
            addView(checkBoxSquare, g2i.d(18, 18.0f, (z8 ? 3 : 5) | 16, z8 ? 19.0f : 0.0f, 0.0f, z8 ? 0.0f : 19.0f, 0.0f));
        } else if (i2 == 1) {
            xg2 xg2Var = new xg2(21, wueVar, context);
            this.e = xg2Var;
            xg2Var.setDrawUnchecked(false);
            xg2Var.setDrawBackgroundAsArc(3);
            xg2Var.b(-1, ave.X5, ave.e7);
            boolean z9 = rf6.a0;
            addView(xg2Var, g2i.d(24, 24.0f, (z9 ? 5 : 3) | 48, z9 ? 0.0f : i + 24, 36.0f, z9 ? i + 24 : 0.0f, 0.0f));
        } else if (i2 == 3) {
            ImageView imageView2 = new ImageView(context);
            this.h = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.account_check);
            bwe.s(imageView2, ave.xi, wueVar, mode);
            imageView2.setVisibility(8);
            boolean z10 = rf6.a0;
            addView(imageView2, g2i.d(24, 24.0f, (z10 ? 3 : 5) | 16, z10 ? i + 10 : 0.0f, 0.0f, z10 ? 0.0f : i + 10, 0.0f));
        }
        if (z) {
            TextView textView2 = new TextView(context);
            this.n = textView2;
            u8i.b(textView2, 0.05f, 1.2f);
            textView2.setTextSize(1, 14.0f);
            bwe.X(textView2, ave.di, wueVar);
            textView2.setImportantForAccessibility(2);
            boolean z11 = rf6.a0;
            addView(textView2, g2i.d(-2, -2.0f, (z11 ? (byte) 3 : (byte) 5) | 48, z11 ? 23.0f : 0.0f, 10.0f, z11 ? 0.0f : 23.0f, 0.0f));
        }
        setFocusable(true);
    }

    public final void a(String str, boolean z, boolean z2, boolean z3, View.OnClickListener onClickListener) {
        TextView textView = this.n;
        if (textView == null) {
            return;
        }
        int i = z2 ? ave.mi : z ? ave.li : (z3 && TextUtils.isEmpty(str)) ? ave.xi : ave.Wd;
        wue wueVar = this.H;
        int u0 = ave.u0(i, wueVar);
        bwe.X(textView, i, wueVar);
        if (z || z2) {
            textView.setText(str);
            textView.setPadding(pm.M(6.0f), pm.M(0.66f), pm.M(6.0f), pm.M(1.0f));
            textView.setTranslationX(pm.M(6.0f));
            ShapeDrawable Z = ave.Z(pm.M(32.0f), ave.q1(0.12f, u0));
            xve K = bwe.K(0.12f, i);
            textView.setBackground(Z);
            bwe.j(textView, Z, K, null, wueVar);
            textView.setOnClickListener(onClickListener);
        } else if (z3 && TextUtils.isEmpty(str)) {
            textView.setText(rf6.M0(2131754375, null));
            textView.setPadding(pm.M(6.0f), pm.M(0.66f), pm.M(6.0f), pm.M(1.0f));
            textView.setTranslationX(pm.M(6.0f));
            rq9 W = ave.W(ave.q1(0.12f, u0), pm.M(32.0f), pm.M(32.0f));
            xve K2 = bwe.K(0.12f, i);
            textView.setBackground(W);
            bwe.j(textView, W, null, K2, wueVar);
            textView.setOnClickListener(onClickListener);
        } else {
            textView.setText(str);
            textView.setPadding(0, 0, 0, 0);
            textView.setTranslationX(0.0f);
            textView.setBackground(null);
            textView.setOnClickListener(onClickListener);
        }
        textView.setVisibility((str != null || z3) ? 0 : 8);
        if (str == null && !z3) {
            h(0, false);
        } else {
            CharSequence text = textView.getText();
            h((int) Math.ceil(textView.getPaint().measureText(text, 0, text.length())), false);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.s6));
        hashSet.add(Integer.valueOf(ave.Rl));
        hashSet.add(Integer.valueOf(ave.X5));
        hashSet.add(Integer.valueOf(ave.e7));
        hashSet.add(Integer.valueOf(ave.mi));
        hashSet.add(Integer.valueOf(ave.li));
        hashSet.add(Integer.valueOf(ave.Wd));
    }

    public final void b(int i, int i2) {
        int i3;
        float f;
        jd0 jd0Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) jd0Var.getLayoutParams();
        layoutParams.leftMargin = pm.M(rf6.a0 ? 0.0f : i + 7);
        layoutParams.rightMargin = pm.M(rf6.a0 ? i + 7 : 0.0f);
        jd0Var.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        boolean z = rf6.a0;
        CheckBoxSquare checkBoxSquare = this.f;
        if (z) {
            i3 = (checkBoxSquare != null ? 18 : 0) + 28;
        } else {
            i3 = i + 64 + i2;
        }
        layoutParams2.leftMargin = pm.M(i3);
        if (rf6.a0) {
            f = i + 64 + i2;
        } else {
            f = (checkBoxSquare != null ? 18 : 0) + 28;
        }
        layoutParams2.rightMargin = pm.M(f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams3.leftMargin = pm.M(rf6.a0 ? 28.0f : i + 64 + i2);
        layoutParams3.rightMargin = pm.M(rf6.a0 ? i + 64 + i2 : 28.0f);
        xg2 xg2Var = this.e;
        if (xg2Var != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) xg2Var.getLayoutParams();
            layoutParams4.leftMargin = pm.M(rf6.a0 ? 0.0f : i + 32 + i2);
            layoutParams4.rightMargin = pm.M(rf6.a0 ? i + 32 + i2 : 0.0f);
        }
    }

    public final void c(boolean z, boolean z2) {
        xg2 xg2Var = this.e;
        if (xg2Var != null) {
            if (xg2Var.getVisibility() != 0) {
                xg2Var.setVisibility(0);
            }
            xg2Var.a(z, z2);
            return;
        }
        CheckBoxSquare checkBoxSquare = this.f;
        if (checkBoxSquare != null) {
            if (checkBoxSquare.getVisibility() != 0) {
                checkBoxSquare.setVisibility(0);
            }
            checkBoxSquare.a(z, z2);
        } else {
            ImageView imageView = this.h;
            if (imageView != null) {
                imageView.setVisibility(z ? 0 : 8);
            }
        }
    }

    public final void d(s8d s8dVar, boolean z) {
        e(s8dVar, null, null, z);
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.r4) {
            this.b.invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.c0 && view == this.a) {
            ct3.a(canvas, ave.P0, (view.getWidth() / 2.0f) + view.getX(), (view.getHeight() / 2.0f) + view.getY(), view.getHeight());
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(Object obj, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        kpa kpaVar = this.b;
        if (obj == null && charSequence == null && charSequence2 == null) {
            this.M = null;
            this.L = null;
            this.J = false;
            this.K = null;
            kpaVar.l("", false);
            this.c.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.M = charSequence2;
        if (charSequence != null && kpaVar != null) {
            try {
                charSequence = wx3.m(charSequence, kpaVar.getPaint().getFontMetricsInt(), false, null, 0);
            } catch (Exception unused) {
            }
        }
        this.L = charSequence;
        this.J = !(obj instanceof String);
        this.K = obj;
        this.W = z;
        setWillNotDraw(!z);
        i(0);
    }

    public final void f(iv7 iv7Var, CharSequence charSequence, boolean z) {
        String M0;
        Object b2;
        boolean z2 = iv7Var.e;
        int i = this.T;
        if (z2) {
            M0 = iv7Var.c <= 0 ? iv7Var.f ? rf6.M0(2131747572, null) : rf6.M0(2131747573, null) : rf6.M0(2131747577, null);
        } else {
            boolean z3 = iv7Var.b;
            int i2 = iv7Var.c;
            int i3 = iv7Var.a;
            int i4 = 2131747388;
            if (i2 != 3 || i3 == Integer.MAX_VALUE) {
                if (i2 != 0 && i2 != 1) {
                    i4 = 2131747433;
                } else if (z3) {
                    M0 = rf6.M0(2131747450, null);
                }
                M0 = rf6.M0(i4, null);
            } else {
                int currentTime = i3 - ConnectionsManager.getInstance(i).getCurrentTime();
                M0 = currentTime <= 0 ? z3 ? rf6.M0(2131747450, null) : rf6.M0(2131747388, null) : currentTime < 3600 ? rf6.a0("WillUnmuteIn", null, 2131742174, rf6.G(currentTime / 60, "Minutes", new Object[0])) : currentTime < 86400 ? rf6.a0("WillUnmuteIn", null, 2131742174, rf6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0])) : currentTime < 31536000 ? rf6.a0("WillUnmuteIn", null, 2131742174, rf6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])) : null;
            }
            if (M0 == null) {
                M0 = rf6.M0(2131747426, null);
            }
            if (iv7Var.f) {
                M0 = M0.concat(", Auto");
            }
        }
        if (nth.B(iv7Var.d)) {
            TLRPC.EncryptedChat c1 = gg7.w1(i).c1(Integer.valueOf((int) (iv7Var.d & 4294967295L)));
            if (c1 == null || (b2 = gg7.w1(i).b2(Long.valueOf(c1.user_id))) == null) {
                return;
            }
            e(b2, charSequence, M0, false);
            return;
        }
        if (nth.D(iv7Var.d)) {
            Object b22 = gg7.w1(i).b2(Long.valueOf(iv7Var.d));
            if (b22 != null) {
                e(b22, charSequence, M0, z);
                return;
            }
            return;
        }
        Object O0 = gg7.w1(i).O0(Long.valueOf(-iv7Var.d));
        if (O0 != null) {
            e(O0, charSequence, M0, z);
        }
    }

    public final void g(int i, aff affVar, boolean z) {
        CharSequence M0;
        long j = affVar.y;
        if (j > 0) {
            s8d b2 = gg7.w1(i).b2(Long.valueOf(j));
            String p = iif.p(b2);
            if (b2 != null) {
                e(b2, null, !TextUtils.isEmpty(p) ? c50.i("@", p) : b2.bot ? rf6.M0(2131753111, null) : b2.contact ? rf6.M0(2131750715, null) : rf6.M0(2131750642, null), z);
                return;
            }
            return;
        }
        iqb O0 = gg7.w1(i).O0(Long.valueOf(-j));
        if (O0 != null) {
            if (O0.participants_count != 0) {
                boolean V = gd2.V(O0);
                int i2 = O0.participants_count;
                M0 = V ? rf6.H(',', "Subscribers", i2) : rf6.H(',', "Members", i2);
            } else {
                M0 = !gd2.t0(O0) ? (!gd2.T(O0) || O0.megagroup) ? rf6.M0(2131748247, null) : rf6.M0(2131752258, null) : (!gd2.T(O0) || O0.megagroup) ? rf6.M0(2131748244, null) : rf6.M0(2131752247, null);
            }
            e(O0, null, M0, z);
        }
    }

    public Object getCurrentObject() {
        return this.K;
    }

    public long getDialogId() {
        return this.b0;
    }

    public CharSequence getName() {
        return this.b.getText();
    }

    public final void h(int i, boolean z) {
        int i2;
        int i3;
        int i4;
        if (i > 0) {
            i += pm.M(6.0f);
        }
        if (rf6.a0) {
            i3 = i;
            i2 = 0;
        } else {
            i2 = i;
            i3 = 0;
        }
        this.b.setPadding(i3, 0, i2, 0);
        if (z) {
            if (rf6.a0) {
                i4 = i;
                i = 0;
            } else {
                i4 = 0;
            }
            this.c.setPadding(i4, 0, i, 0);
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0350  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v4, types: [android.graphics.drawable.Drawable, boolean[], int[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void i(int i) {
        s8d s8dVar;
        iqb iqbVar;
        TLRPC.FileLocation fileLocation;
        String str;
        ?? r10;
        nd0 nd0Var;
        boolean z;
        String str2;
        boolean z2;
        float f;
        int i2;
        t9d t9dVar;
        TextView textView;
        ImageView imageView;
        boolean z3;
        String str3;
        boolean z4;
        TLRPC.FileLocation fileLocation2;
        this.b0 = 0L;
        this.c0 = false;
        Object obj = this.K;
        if (obj instanceof s8d) {
            s8dVar = (s8d) obj;
            q9d q9dVar = s8dVar.photo;
            TLRPC.FileLocation fileLocation3 = q9dVar != null ? q9dVar.photo_small : null;
            this.b0 = s8dVar.id;
            fileLocation = fileLocation3;
            iqbVar = null;
        } else if (obj instanceof iqb) {
            iqb iqbVar2 = (iqb) obj;
            wsb wsbVar = iqbVar2.photo;
            TLRPC.FileLocation fileLocation4 = wsbVar != null ? wsbVar.photo_small : null;
            this.b0 = iqbVar2.id;
            this.c0 = gd2.Y(iqbVar2);
            fileLocation = fileLocation4;
            iqbVar = iqbVar2;
            s8dVar = null;
        } else {
            s8dVar = null;
            iqbVar = null;
            fileLocation = null;
        }
        String str4 = "";
        if (i != 0) {
            int i3 = gg7.A5;
            boolean z5 = (i & 2) != 0 && ((fileLocation2 = this.S) == null ? fileLocation != null : !(fileLocation != null && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.local_id == fileLocation.local_id));
            if (s8dVar != null && !z5 && (i & 4) != 0) {
                t9d t9dVar2 = s8dVar.status;
                if ((t9dVar2 != null ? t9dVar2.expires : 0) != this.R) {
                    z5 = true;
                }
            }
            if (z5 || this.L != null || this.Q == null || (i & 1) == 0) {
                str3 = null;
                z4 = z5;
            } else {
                if (s8dVar != null) {
                    str3 = pm.G2(pm.E2(iif.r(s8dVar)));
                } else {
                    str3 = pm.G2(pm.E2(iqbVar == null ? "" : iqbVar.title));
                }
                z4 = z5;
                if (!str3.equals(this.Q)) {
                    z4 = true;
                }
            }
            if (!z4) {
                return;
            } else {
                str = str3;
            }
        } else {
            str = null;
        }
        boolean z6 = this.K instanceof String;
        jd0 jd0Var = this.a;
        kpa kpaVar = this.c;
        kpa kpaVar2 = this.b;
        nd0 nd0Var2 = this.I;
        if (z6) {
            ((FrameLayout.LayoutParams) kpaVar2.getLayoutParams()).topMargin = pm.M(19.0f);
            String str5 = (String) this.K;
            str5.getClass();
            switch (str5) {
                case "archived":
                    nd0Var2.f(11);
                    break;
                case "groups":
                    nd0Var2.f(6);
                    break;
                case "non_contacts":
                    nd0Var2.f(5);
                    break;
                case "contacts":
                    nd0Var2.f(4);
                    break;
                case "new_chats":
                    nd0Var2.f(24);
                    break;
                case "bots":
                    nd0Var2.f(8);
                    break;
                case "read":
                    nd0Var2.f(10);
                    break;
                case "muted":
                    nd0Var2.f(9);
                    break;
                case "existing_chats":
                    nd0Var2.f(23);
                    break;
                case "channels":
                    nd0Var2.f(7);
                    break;
            }
            jd0Var.p(null, "50_50", nd0Var2);
            this.M = "";
            nd0Var = nd0Var2;
            r10 = 0;
        } else {
            ((FrameLayout.LayoutParams) kpaVar2.getLayoutParams()).topMargin = pm.M(10.0f);
            if (s8dVar == null) {
                r10 = 0;
                z = false;
                r10 = 0;
                if (iqbVar != null) {
                    nd0Var2.o(iqbVar);
                } else {
                    CharSequence charSequence = this.L;
                    int i4 = this.N;
                    if (charSequence != null) {
                        String charSequence2 = charSequence.toString();
                        nd0Var = nd0Var2;
                        nd0Var.j(i4, charSequence2, null, null);
                    } else {
                        nd0Var = nd0Var2;
                        nd0Var.j(i4, "#", null, null);
                    }
                }
            } else {
                if (this.O && iif.D(s8dVar)) {
                    kpaVar2.l(rf6.M0(2131745430, null), true);
                    kpaVar.l(null, false);
                    nd0Var2.f(1);
                    jd0Var.n(null, "50_50", nd0Var2, s8dVar);
                    ((FrameLayout.LayoutParams) kpaVar2.getLayoutParams()).topMargin = pm.M(19.0f);
                    return;
                }
                z = false;
                z = false;
                nd0Var2.p(s8dVar);
                t9d t9dVar3 = s8dVar.status;
                if (t9dVar3 != null) {
                    this.R = t9dVar3.expires;
                } else {
                    this.R = 0;
                }
            }
            nd0Var = nd0Var2;
            r10 = z;
        }
        CharSequence charSequence3 = this.L;
        wue wueVar = this.H;
        if (charSequence3 != null) {
            this.Q = r10;
            String str6 = this.P;
            if (str6 != null) {
                charSequence3 = pm.y1(charSequence3, str6, wueVar);
            }
            if (charSequence3 != null) {
                try {
                    z3 = false;
                    try {
                        charSequence3 = wx3.m(charSequence3, kpaVar2.getPaint().getFontMetricsInt(), false, r10, 0);
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                }
                kpaVar2.l(charSequence3, z3);
            }
            z3 = false;
            kpaVar2.l(charSequence3, z3);
        } else {
            if (s8dVar != null) {
                String r = str == null ? iif.r(s8dVar) : pm.G2(pm.E2(str));
                this.Q = r;
                str2 = r;
            } else if (iqbVar != null) {
                if (str == null) {
                    str = iqbVar.title;
                }
                String G2 = pm.G2(pm.E2(str));
                this.Q = G2;
                str2 = G2;
            } else {
                this.Q = "";
                str2 = str4;
            }
            String str7 = this.P;
            CharSequence charSequence4 = str2;
            if (str7 != null) {
                charSequence4 = pm.y1(str2, str7, wueVar);
            }
            if (charSequence4 != null) {
                try {
                    z2 = false;
                    try {
                        charSequence4 = wx3.m(charSequence4, kpaVar2.getPaint().getFontMetricsInt(), false, r10, 0);
                    } catch (Exception unused3) {
                    }
                } catch (Exception unused4) {
                }
                kpaVar2.l(charSequence4, z2);
            }
            z2 = false;
            kpaVar2.l(charSequence4, z2);
        }
        long c = s8dVar != null ? nth.c(s8dVar) : iqbVar != null ? nth.c(iqbVar) : 0L;
        cn cnVar = this.w;
        if (c == 0) {
            cnVar.g(r10, false);
            kpaVar2.setLeftDrawable((Drawable) r10);
        } else {
            cnVar.j(c, false);
            cnVar.k(Integer.valueOf(ave.u0(ave.t9, wueVar)));
            kpaVar2.setLeftDrawable(cnVar);
        }
        int i5 = this.T;
        if (s8dVar != null) {
            gg7.w1(i5);
            if (gg7.J2(s8dVar) && !gg7.w1(i5).R3()) {
                if (nth.f(s8dVar.emoji_status) != 0) {
                    long f2 = nth.f(s8dVar.emoji_status);
                    cn cnVar2 = this.x;
                    f = 14.0f;
                    cnVar2.j(f2, false);
                    cnVar2.k(Integer.valueOf(ave.u0(ave.t9, wueVar)));
                    kpaVar2.i(cnVar2);
                } else {
                    f = 14.0f;
                    if (this.s == null) {
                        this.s = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                        bi3 bi3Var = new bi3(this.s, pm.M(14.0f), pm.M(14.0f), (byte) 2);
                        this.s = bi3Var;
                        bwe.x(this, bi3Var, ave.t9, wueVar, PorterDuff.Mode.MULTIPLY);
                    }
                    kpaVar2.i(this.s);
                }
                kpaVar2.setRightDrawableTopPadding(-pm.M(0.5f));
                if (this.M == null) {
                    kpaVar.setTextColor(this.U);
                    CharSequence charSequence5 = this.M;
                    String str8 = this.P;
                    if (str8 != null) {
                        charSequence5 = pm.y1(charSequence5, str8, wueVar);
                    }
                    i2 = 0;
                    kpaVar.l(charSequence5, false);
                } else if (s8dVar == null) {
                    i2 = 0;
                } else if (s8dVar.bot) {
                    kpaVar.setTextColor(this.U);
                    if (s8dVar.bot_chat_history || ((textView = this.n) != null && textView.getVisibility() == 0)) {
                        i2 = 0;
                        kpaVar.l(rf6.M0(2131752889, r10), false);
                    } else {
                        i2 = 0;
                        kpaVar.l(rf6.M0(2131752890, r10), false);
                    }
                } else if (s8dVar.id == zhf.h(i5).e() || (((t9dVar = s8dVar.status) != null && t9dVar.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || gg7.w1(i5).f0.containsKey(Long.valueOf(s8dVar.id)))) {
                    i2 = 0;
                    kpaVar.setTextColor(this.V);
                    kpaVar.l(rf6.M0(2131747358, r10), false);
                } else {
                    kpaVar.setTextColor(this.U);
                    i2 = 0;
                    kpaVar.l(rf6.d0(i5, s8dVar, r10, r10), false);
                }
                imageView = this.d;
                if (imageView.getVisibility() != 0) {
                    imageView.setVisibility(8);
                    imageView.setImageResource(i2);
                } else {
                    imageView.getVisibility();
                }
                this.S = fileLocation;
                if (s8dVar == null) {
                    jd0Var.g(s8dVar, nd0Var);
                } else if (iqbVar != null) {
                    jd0Var.g(iqbVar, nd0Var);
                } else {
                    jd0Var.setImageDrawable(nd0Var);
                }
                jd0Var.setRoundRadius(!this.c0 ? pm.M(12.777778f) : (iqbVar == null || !iqbVar.forum) ? pm.M(24.0f) : pm.M(f));
                bwe.W(kpaVar2, ave.A6, wueVar);
            }
        }
        f = 14.0f;
        kpaVar2.i(r10);
        kpaVar2.setRightDrawableTopPadding(0);
        if (this.M == null) {
        }
        imageView = this.d;
        if (imageView.getVisibility() != 0) {
        }
        this.S = fileLocation;
        if (s8dVar == null) {
        }
        jd0Var.setRoundRadius(!this.c0 ? pm.M(12.777778f) : (iqbVar == null || !iqbVar.forum) ? pm.M(24.0f) : pm.M(f));
        bwe.W(kpaVar2, ave.A6, wueVar);
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        CheckBoxSquare checkBoxSquare = this.f;
        if (checkBoxSquare != null) {
            checkBoxSquare.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.e().b(this, ws7.r4);
        this.x.a();
        this.w.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.e().n(this, ws7.r4);
        this.x.b();
        this.w.b();
        this.a0.g();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.W) {
            canvas.drawLine(rf6.a0 ? 0.0f : pm.M(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (rf6.a0 ? pm.M(68.0f) : 0), getMeasuredHeight() - 1, ave.h0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        CheckBoxSquare checkBoxSquare = this.f;
        if (checkBoxSquare == null || checkBoxSquare.getVisibility() != 0) {
            xg2 xg2Var = this.e;
            if (xg2Var != null && xg2Var.getVisibility() == 0) {
                accessibilityNodeInfo.setCheckable(true);
                accessibilityNodeInfo.setChecked(xg2Var.a.q);
                accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            }
        } else {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(checkBoxSquare.h);
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        }
        StringBuilder sb = new StringBuilder();
        kpa kpaVar = this.b;
        if (kpaVar != null) {
            CharSequence text = kpaVar.getText();
            if (!TextUtils.isEmpty(text)) {
                sb.append(text);
            }
        }
        TextView textView = this.n;
        if (textView != null && textView.getVisibility() == 0) {
            CharSequence text2 = textView.getText();
            if (!TextUtils.isEmpty(text2)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(text2);
            }
        }
        kpa kpaVar2 = this.c;
        if (kpaVar2 != null) {
            CharSequence text3 = kpaVar2.getText();
            if (!TextUtils.isEmpty(text3)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(text3);
            }
        }
        if (sb.length() > 0) {
            accessibilityNodeInfo.setContentDescription(sb);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(this.d0 ? 56.0f : 58.0f) + (this.W ? 1 : 0), TLObject.FLAG_30));
    }

    public void setAddButtonVisible(boolean z) {
        TextView textView = this.r;
        if (textView == null) {
            return;
        }
        textView.setVisibility(z ? 0 : 8);
    }

    public void setAvatarPadding(int i) {
        b(i, 0);
    }

    public void setCallCellStyle(int i) {
        this.d0 = true;
        kpa kpaVar = this.b;
        kpaVar.setTextSize(15);
        boolean z = rf6.a0;
        kpaVar.setLayoutParams(g2i.d(-1, 20.0f, (z ? 5 : 3) | 48, z ? 30.0f : i + 66, 10.0f, z ? i + 66 : 30.0f, 0.0f));
        kpa kpaVar2 = this.c;
        kpaVar2.setTextSize(13);
        boolean z2 = rf6.a0;
        kpaVar2.setLayoutParams(g2i.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 30.0f : i + 66, 32.0f, z2 ? i + 66 : 30.0f, 0.0f));
        int M = pm.M(22.0f);
        jd0 jd0Var = this.a;
        jd0Var.setRoundRadius(M);
        boolean z3 = rf6.a0;
        jd0Var.setLayoutParams(g2i.d(44, 44.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 8, 6.0f, z3 ? i + 8 : 0.0f, 0.0f));
        xg2 xg2Var = this.e;
        if (xg2Var != null) {
            boolean z4 = rf6.a0;
            xg2Var.setLayoutParams(g2i.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : i + 37, 32.0f, z4 ? i + 37 : 0.0f, 0.0f));
        }
    }

    public void setCheckDisabled(boolean z) {
        CheckBoxSquare checkBoxSquare = this.f;
        if (checkBoxSquare != null) {
            checkBoxSquare.setDisabled(z);
        }
    }

    public void setCloseIcon(View.OnClickListener onClickListener) {
        ImageView imageView = this.y;
        if (onClickListener == null) {
            if (imageView != null) {
                removeView(imageView);
                this.y = null;
                return;
            }
            return;
        }
        if (imageView == null) {
            ImageView imageView2 = new ImageView(getContext());
            this.y = imageView2;
            imageView2.setScaleType(ImageView.ScaleType.CENTER);
            u8i.a(this.y);
            this.y.setImageResource(R.drawable.ic_close_white);
            ImageView imageView3 = this.y;
            int i = ave.u6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            wue wueVar = this.H;
            bwe.s(imageView3, i, wueVar, mode);
            ImageView imageView4 = this.y;
            int i2 = ave.c6;
            bwe.R(imageView4, ave.d0(ave.u0(i2, wueVar), 5, -1), null, bwe.M(i2), wueVar);
            ImageView imageView5 = this.y;
            boolean z = rf6.a0;
            addView(imageView5, g2i.d(30, 30.0f, (z ? 3 : 5) | 16, z ? 14.0f : 0.0f, 0.0f, z ? 0.0f : 14.0f, 0.0f));
        }
        this.y.setOnClickListener(onClickListener);
    }

    public void setCurrentId(int i) {
        this.N = i;
    }

    public void setNameTypeface(Typeface typeface) {
        this.b.setTypeface(typeface);
    }

    public void setQuery(String str) {
        this.P = str;
        i(0);
    }

    public void setSelfAsSavedMessages(boolean z) {
        this.O = z;
    }

    @Override // tue
    public final void updateColors() {
        try {
            int i = this.U;
            int i2 = this.V;
            wue wueVar = this.H;
            if (!this.e0) {
                this.U = ave.u0(ave.s6, wueVar);
                this.V = ave.u0(ave.Rl, wueVar);
            }
            kpa kpaVar = this.c;
            if (kpaVar != null) {
                int textColor = kpaVar.getTextColor();
                if (textColor == i2 && i2 != i) {
                    kpaVar.setTextColor(this.V);
                } else if (textColor == i) {
                    kpaVar.setTextColor(this.U);
                }
            }
            jd0 jd0Var = this.a;
            if (jd0Var != null) {
                jd0Var.invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public whf(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
