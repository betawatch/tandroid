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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class vhf extends FrameLayout implements fq7, xue {
    public final ave H;
    public final md0 I;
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
    public final id0 a;
    public final t72 a0;
    public final nka b;
    public long b0;
    public final nka c;
    public boolean c0;
    public final ImageView d;
    public boolean d0;
    public final cg2 e;
    public boolean e0;
    public final CheckBoxSquare f;
    public final ImageView h;
    public final TextView n;
    public final TextView r;
    public Drawable s;
    public final cn w;
    public final cn x;
    public ImageView y;

    public vhf(int i, int i2, ave aveVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        int i4;
        int i5;
        this.T = yhf.w0;
        this.a0 = new t72((ViewGroup) this, (byte) 3);
        this.H = aveVar;
        if (z2) {
            TextView textView = new TextView(context);
            this.r = textView;
            textView.setGravity(17);
            vd4.x(textView, eve.Bi, aveVar, 1, 14.0f);
            textView.setBackground(wue.f(eve.xi, 14.0f));
            textView.setText(md6.M0(2131754479, null));
            textView.setPadding(pm.M(17.0f), 0, pm.M(17.0f), 0);
            boolean z3 = md6.a0;
            addView(textView, f2i.d(-2, 28.0f, (z3 ? 3 : 5) | 48, z3 ? 14.0f : 0.0f, 15.0f, z3 ? 0.0f : 14.0f, 0.0f));
            i3 = (int) Math.ceil((qm8.e(textView, textView.getPaint()) + pm.M(48.0f)) / pm.p);
        } else {
            i3 = 0;
        }
        this.U = eve.u0(eve.s6, aveVar);
        this.V = eve.u0(eve.Rl, aveVar);
        this.I = new md0((ave) null);
        id0 id0Var = new id0((byte) 10, context, this);
        this.a = id0Var;
        id0Var.setRoundRadius(pm.M(24.0f));
        boolean z4 = md6.a0;
        addView(id0Var, f2i.d(46, 46.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : i + 7, 6.0f, z4 ? i + 7 : 0.0f, 0.0f));
        setClipChildren(false);
        nka nkaVar = new nka(context);
        this.b = nkaVar;
        fwe.W(nkaVar, eve.A6, aveVar);
        nkaVar.setTypeface(pm.o());
        nkaVar.setTextSize(16);
        nkaVar.setGravity((md6.a0 ? 5 : 3) | 48);
        boolean z5 = md6.a0;
        int i6 = (z5 ? 5 : 3) | 48;
        if (z5) {
            i4 = (i2 == 2 ? 18 : 0) + 28 + i3;
        } else {
            i4 = i + 64;
        }
        float f = i4;
        if (z5) {
            i5 = i + 64;
        } else {
            i5 = (i2 != 2 ? 0 : 18) + 28 + i3;
        }
        addView(nkaVar, f2i.d(-1, 20.0f, i6, f, 10.0f, i5, 0.0f));
        this.w = new cn(pm.M(20.0f), nkaVar);
        this.x = new cn(pm.M(20.0f), nkaVar);
        nka nkaVar2 = new nka(context);
        this.c = nkaVar2;
        nkaVar2.setTextSize(15);
        nkaVar2.setGravity((md6.a0 ? 5 : 3) | 48);
        boolean z6 = md6.a0;
        addView(nkaVar2, f2i.d(-1, 20.0f, (z6 ? 5 : 3) | 48, z6 ? i3 + 28 : i + 64, 32.0f, z6 ? i + 64 : i3 + 28, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i7 = eve.g6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        fwe.s(imageView, i7, aveVar, mode);
        imageView.setVisibility(8);
        boolean z7 = md6.a0;
        addView(imageView, f2i.d(-2, -2.0f, (z7 ? 5 : 3) | 16, z7 ? 0.0f : 16.0f, 0.0f, z7 ? 16.0f : 0.0f, 0.0f));
        if (i2 == 2) {
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
            this.f = checkBoxSquare;
            boolean z8 = md6.a0;
            addView(checkBoxSquare, f2i.d(18, 18.0f, (z8 ? 3 : 5) | 16, z8 ? 19.0f : 0.0f, 0.0f, z8 ? 0.0f : 19.0f, 0.0f));
        } else if (i2 == 1) {
            cg2 cg2Var = new cg2(21, aveVar, context);
            this.e = cg2Var;
            cg2Var.setDrawUnchecked(false);
            cg2Var.setDrawBackgroundAsArc(3);
            cg2Var.b(-1, eve.X5, eve.e7);
            boolean z9 = md6.a0;
            addView(cg2Var, f2i.d(24, 24.0f, (z9 ? 5 : 3) | 48, z9 ? 0.0f : i + 24, 36.0f, z9 ? i + 24 : 0.0f, 0.0f));
        } else if (i2 == 3) {
            ImageView imageView2 = new ImageView(context);
            this.h = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.account_check);
            fwe.s(imageView2, eve.xi, aveVar, mode);
            imageView2.setVisibility(8);
            boolean z10 = md6.a0;
            addView(imageView2, f2i.d(24, 24.0f, (z10 ? 3 : 5) | 16, z10 ? i + 10 : 0.0f, 0.0f, z10 ? 0.0f : i + 10, 0.0f));
        }
        if (z) {
            TextView textView2 = new TextView(context);
            this.n = textView2;
            bai.b(textView2, 0.05f, 1.2f);
            textView2.setTextSize(1, 14.0f);
            fwe.X(textView2, eve.di, aveVar);
            textView2.setImportantForAccessibility(2);
            boolean z11 = md6.a0;
            addView(textView2, f2i.d(-2, -2.0f, (z11 ? (byte) 3 : (byte) 5) | 48, z11 ? 23.0f : 0.0f, 10.0f, z11 ? 0.0f : 23.0f, 0.0f));
        }
        setFocusable(true);
    }

    public final void a(String str, boolean z, boolean z2, boolean z3, View.OnClickListener onClickListener) {
        TextView textView = this.n;
        if (textView == null) {
            return;
        }
        int i = z2 ? eve.mi : z ? eve.li : (z3 && TextUtils.isEmpty(str)) ? eve.xi : eve.Wd;
        ave aveVar = this.H;
        int u0 = eve.u0(i, aveVar);
        fwe.X(textView, i, aveVar);
        if (z || z2) {
            textView.setText(str);
            textView.setPadding(pm.M(6.0f), pm.M(0.66f), pm.M(6.0f), pm.M(1.0f));
            textView.setTranslationX(pm.M(6.0f));
            ShapeDrawable Z = eve.Z(pm.M(32.0f), eve.q1(0.12f, u0));
            bwe K = fwe.K(0.12f, i);
            textView.setBackground(Z);
            fwe.j(textView, Z, K, null, aveVar);
            textView.setOnClickListener(onClickListener);
        } else if (z3 && TextUtils.isEmpty(str)) {
            textView.setText(md6.M0(2131754375, null));
            textView.setPadding(pm.M(6.0f), pm.M(0.66f), pm.M(6.0f), pm.M(1.0f));
            textView.setTranslationX(pm.M(6.0f));
            km9 W = eve.W(eve.q1(0.12f, u0), pm.M(32.0f), pm.M(32.0f));
            bwe K2 = fwe.K(0.12f, i);
            textView.setBackground(W);
            fwe.j(textView, W, null, K2, aveVar);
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

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.s6));
        hashSet.add(Integer.valueOf(eve.Rl));
        hashSet.add(Integer.valueOf(eve.X5));
        hashSet.add(Integer.valueOf(eve.e7));
        hashSet.add(Integer.valueOf(eve.mi));
        hashSet.add(Integer.valueOf(eve.li));
        hashSet.add(Integer.valueOf(eve.Wd));
    }

    public final void b(int i, int i2) {
        int i3;
        float f;
        id0 id0Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) id0Var.getLayoutParams();
        layoutParams.leftMargin = pm.M(md6.a0 ? 0.0f : i + 7);
        layoutParams.rightMargin = pm.M(md6.a0 ? i + 7 : 0.0f);
        id0Var.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        boolean z = md6.a0;
        CheckBoxSquare checkBoxSquare = this.f;
        if (z) {
            i3 = (checkBoxSquare != null ? 18 : 0) + 28;
        } else {
            i3 = i + 64 + i2;
        }
        layoutParams2.leftMargin = pm.M(i3);
        if (md6.a0) {
            f = i + 64 + i2;
        } else {
            f = (checkBoxSquare != null ? 18 : 0) + 28;
        }
        layoutParams2.rightMargin = pm.M(f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams3.leftMargin = pm.M(md6.a0 ? 28.0f : i + 64 + i2);
        layoutParams3.rightMargin = pm.M(md6.a0 ? i + 64 + i2 : 28.0f);
        cg2 cg2Var = this.e;
        if (cg2Var != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) cg2Var.getLayoutParams();
            layoutParams4.leftMargin = pm.M(md6.a0 ? 0.0f : i + 32 + i2);
            layoutParams4.rightMargin = pm.M(md6.a0 ? i + 32 + i2 : 0.0f);
        }
    }

    public final void c(boolean z, boolean z2) {
        cg2 cg2Var = this.e;
        if (cg2Var != null) {
            if (cg2Var.getVisibility() != 0) {
                cg2Var.setVisibility(0);
            }
            cg2Var.a(z, z2);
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

    public final void d(w8d w8dVar, boolean z) {
        e(w8dVar, null, null, z);
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.r4) {
            this.b.invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.c0 && view == this.a) {
            sr3.a(canvas, eve.P0, (view.getWidth() / 2.0f) + view.getX(), (view.getHeight() / 2.0f) + view.getY(), view.getHeight());
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(Object obj, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        nka nkaVar = this.b;
        if (obj == null && charSequence == null && charSequence2 == null) {
            this.M = null;
            this.L = null;
            this.J = false;
            this.K = null;
            nkaVar.l("", false);
            this.c.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.M = charSequence2;
        if (charSequence != null && nkaVar != null) {
            try {
                charSequence = lw3.m(charSequence, nkaVar.getPaint().getFontMetricsInt(), false, null, 0);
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

    public final void f(vs7 vs7Var, CharSequence charSequence, boolean z) {
        String M0;
        Object b2;
        boolean z2 = vs7Var.e;
        int i = this.T;
        if (z2) {
            M0 = vs7Var.c <= 0 ? vs7Var.f ? md6.M0(2131747572, null) : md6.M0(2131747573, null) : md6.M0(2131747577, null);
        } else {
            boolean z3 = vs7Var.b;
            int i2 = vs7Var.c;
            int i3 = vs7Var.a;
            int i4 = 2131747388;
            if (i2 != 3 || i3 == Integer.MAX_VALUE) {
                if (i2 != 0 && i2 != 1) {
                    i4 = 2131747433;
                } else if (z3) {
                    M0 = md6.M0(2131747450, null);
                }
                M0 = md6.M0(i4, null);
            } else {
                int currentTime = i3 - ConnectionsManager.getInstance(i).getCurrentTime();
                M0 = currentTime <= 0 ? z3 ? md6.M0(2131747450, null) : md6.M0(2131747388, null) : currentTime < 3600 ? md6.a0("WillUnmuteIn", null, 2131742112, md6.G(currentTime / 60, "Minutes", new Object[0])) : currentTime < 86400 ? md6.a0("WillUnmuteIn", null, 2131742112, md6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0])) : currentTime < 31536000 ? md6.a0("WillUnmuteIn", null, 2131742112, md6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])) : null;
            }
            if (M0 == null) {
                M0 = md6.M0(2131747426, null);
            }
            if (vs7Var.f) {
                M0 = M0.concat(", Auto");
            }
        }
        if (pth.B(vs7Var.d)) {
            eub c1 = rd7.w1(i).c1(Integer.valueOf((int) (vs7Var.d & 4294967295L)));
            if (c1 == null || (b2 = rd7.w1(i).b2(Long.valueOf(c1.user_id))) == null) {
                return;
            }
            e(b2, charSequence, M0, false);
            return;
        }
        if (pth.D(vs7Var.d)) {
            Object b22 = rd7.w1(i).b2(Long.valueOf(vs7Var.d));
            if (b22 != null) {
                e(b22, charSequence, M0, z);
                return;
            }
            return;
        }
        Object O0 = rd7.w1(i).O0(Long.valueOf(-vs7Var.d));
        if (O0 != null) {
            e(O0, charSequence, M0, z);
        }
    }

    public final void g(int i, zef zefVar, boolean z) {
        CharSequence M0;
        long j = zefVar.y;
        if (j > 0) {
            w8d b2 = rd7.w1(i).b2(Long.valueOf(j));
            String p = hif.p(b2);
            if (b2 != null) {
                e(b2, null, !TextUtils.isEmpty(p) ? b50.i("@", p) : b2.bot ? md6.M0(2131753111, null) : b2.contact ? md6.M0(2131750715, null) : md6.M0(2131750642, null), z);
                return;
            }
            return;
        }
        jlb O0 = rd7.w1(i).O0(Long.valueOf(-j));
        if (O0 != null) {
            if (O0.participants_count != 0) {
                boolean V = lc2.V(O0);
                int i2 = O0.participants_count;
                M0 = V ? md6.H(',', "Subscribers", i2) : md6.H(',', "Members", i2);
            } else {
                M0 = !lc2.t0(O0) ? (!lc2.T(O0) || O0.megagroup) ? md6.M0(2131748247, null) : md6.M0(2131752258, null) : (!lc2.T(O0) || O0.megagroup) ? md6.M0(2131748244, null) : md6.M0(2131752247, null);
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
        if (md6.a0) {
            i3 = i;
            i2 = 0;
        } else {
            i2 = i;
            i3 = 0;
        }
        this.b.setPadding(i3, 0, i2, 0);
        if (z) {
            if (md6.a0) {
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
        w8d w8dVar;
        jlb jlbVar;
        TLRPC.FileLocation fileLocation;
        String str;
        ?? r10;
        md0 md0Var;
        boolean z;
        String str2;
        boolean z2;
        float f;
        int i2;
        x9d x9dVar;
        TextView textView;
        ImageView imageView;
        boolean z3;
        String str3;
        boolean z4;
        TLRPC.FileLocation fileLocation2;
        this.b0 = 0L;
        this.c0 = false;
        Object obj = this.K;
        if (obj instanceof w8d) {
            w8dVar = (w8d) obj;
            u9d u9dVar = w8dVar.photo;
            TLRPC.FileLocation fileLocation3 = u9dVar != null ? u9dVar.photo_small : null;
            this.b0 = w8dVar.id;
            fileLocation = fileLocation3;
            jlbVar = null;
        } else if (obj instanceof jlb) {
            jlb jlbVar2 = (jlb) obj;
            cob cobVar = jlbVar2.photo;
            TLRPC.FileLocation fileLocation4 = cobVar != null ? cobVar.photo_small : null;
            this.b0 = jlbVar2.id;
            this.c0 = lc2.Y(jlbVar2);
            fileLocation = fileLocation4;
            jlbVar = jlbVar2;
            w8dVar = null;
        } else {
            w8dVar = null;
            jlbVar = null;
            fileLocation = null;
        }
        String str4 = "";
        if (i != 0) {
            int i3 = rd7.A5;
            boolean z5 = (i & 2) != 0 && ((fileLocation2 = this.S) == null ? fileLocation != null : !(fileLocation != null && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.local_id == fileLocation.local_id));
            if (w8dVar != null && !z5 && (i & 4) != 0) {
                x9d x9dVar2 = w8dVar.status;
                if ((x9dVar2 != null ? x9dVar2.expires : 0) != this.R) {
                    z5 = true;
                }
            }
            if (z5 || this.L != null || this.Q == null || (i & 1) == 0) {
                str3 = null;
                z4 = z5;
            } else {
                if (w8dVar != null) {
                    str3 = pm.G2(pm.E2(hif.r(w8dVar)));
                } else {
                    str3 = pm.G2(pm.E2(jlbVar == null ? "" : jlbVar.title));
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
        id0 id0Var = this.a;
        nka nkaVar = this.c;
        nka nkaVar2 = this.b;
        md0 md0Var2 = this.I;
        if (z6) {
            ((FrameLayout.LayoutParams) nkaVar2.getLayoutParams()).topMargin = pm.M(19.0f);
            String str5 = (String) this.K;
            str5.getClass();
            switch (str5) {
                case "archived":
                    md0Var2.f(11);
                    break;
                case "groups":
                    md0Var2.f(6);
                    break;
                case "non_contacts":
                    md0Var2.f(5);
                    break;
                case "contacts":
                    md0Var2.f(4);
                    break;
                case "new_chats":
                    md0Var2.f(24);
                    break;
                case "bots":
                    md0Var2.f(8);
                    break;
                case "read":
                    md0Var2.f(10);
                    break;
                case "muted":
                    md0Var2.f(9);
                    break;
                case "existing_chats":
                    md0Var2.f(23);
                    break;
                case "channels":
                    md0Var2.f(7);
                    break;
            }
            id0Var.p(null, "50_50", md0Var2);
            this.M = "";
            md0Var = md0Var2;
            r10 = 0;
        } else {
            ((FrameLayout.LayoutParams) nkaVar2.getLayoutParams()).topMargin = pm.M(10.0f);
            if (w8dVar == null) {
                r10 = 0;
                z = false;
                r10 = 0;
                if (jlbVar != null) {
                    md0Var2.o(jlbVar);
                } else {
                    CharSequence charSequence = this.L;
                    int i4 = this.N;
                    if (charSequence != null) {
                        String charSequence2 = charSequence.toString();
                        md0Var = md0Var2;
                        md0Var.j(i4, charSequence2, null, null);
                    } else {
                        md0Var = md0Var2;
                        md0Var.j(i4, "#", null, null);
                    }
                }
            } else {
                if (this.O && hif.D(w8dVar)) {
                    nkaVar2.l(md6.M0(2131745430, null), true);
                    nkaVar.l(null, false);
                    md0Var2.f(1);
                    id0Var.m(null, "50_50", md0Var2, w8dVar);
                    ((FrameLayout.LayoutParams) nkaVar2.getLayoutParams()).topMargin = pm.M(19.0f);
                    return;
                }
                z = false;
                z = false;
                md0Var2.p(w8dVar);
                x9d x9dVar3 = w8dVar.status;
                if (x9dVar3 != null) {
                    this.R = x9dVar3.expires;
                } else {
                    this.R = 0;
                }
            }
            md0Var = md0Var2;
            r10 = z;
        }
        CharSequence charSequence3 = this.L;
        ave aveVar = this.H;
        if (charSequence3 != null) {
            this.Q = r10;
            String str6 = this.P;
            if (str6 != null) {
                charSequence3 = pm.y1(charSequence3, str6, aveVar);
            }
            if (charSequence3 != null) {
                try {
                    z3 = false;
                    try {
                        charSequence3 = lw3.m(charSequence3, nkaVar2.getPaint().getFontMetricsInt(), false, r10, 0);
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                }
                nkaVar2.l(charSequence3, z3);
            }
            z3 = false;
            nkaVar2.l(charSequence3, z3);
        } else {
            if (w8dVar != null) {
                String r = str == null ? hif.r(w8dVar) : pm.G2(pm.E2(str));
                this.Q = r;
                str2 = r;
            } else if (jlbVar != null) {
                if (str == null) {
                    str = jlbVar.title;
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
                charSequence4 = pm.y1(str2, str7, aveVar);
            }
            if (charSequence4 != null) {
                try {
                    z2 = false;
                    try {
                        charSequence4 = lw3.m(charSequence4, nkaVar2.getPaint().getFontMetricsInt(), false, r10, 0);
                    } catch (Exception unused3) {
                    }
                } catch (Exception unused4) {
                }
                nkaVar2.l(charSequence4, z2);
            }
            z2 = false;
            nkaVar2.l(charSequence4, z2);
        }
        long c = w8dVar != null ? pth.c(w8dVar) : jlbVar != null ? pth.c(jlbVar) : 0L;
        cn cnVar = this.w;
        if (c == 0) {
            cnVar.i(r10, false);
            nkaVar2.setLeftDrawable((Drawable) r10);
        } else {
            cnVar.j(c, false);
            cnVar.k(Integer.valueOf(eve.u0(eve.t9, aveVar)));
            nkaVar2.setLeftDrawable(cnVar);
        }
        int i5 = this.T;
        if (w8dVar != null) {
            rd7.w1(i5);
            if (rd7.J2(w8dVar) && !rd7.w1(i5).R3()) {
                if (pth.f(w8dVar.emoji_status) != 0) {
                    long f2 = pth.f(w8dVar.emoji_status);
                    cn cnVar2 = this.x;
                    f = 14.0f;
                    cnVar2.j(f2, false);
                    cnVar2.k(Integer.valueOf(eve.u0(eve.t9, aveVar)));
                    nkaVar2.i(cnVar2);
                } else {
                    f = 14.0f;
                    if (this.s == null) {
                        this.s = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                        yg3 yg3Var = new yg3(this.s, pm.M(14.0f), pm.M(14.0f), (byte) 2);
                        this.s = yg3Var;
                        fwe.x(this, yg3Var, eve.t9, aveVar, PorterDuff.Mode.MULTIPLY);
                    }
                    nkaVar2.i(this.s);
                }
                nkaVar2.setRightDrawableTopPadding(-pm.M(0.5f));
                if (this.M == null) {
                    nkaVar.setTextColor(this.U);
                    CharSequence charSequence5 = this.M;
                    String str8 = this.P;
                    if (str8 != null) {
                        charSequence5 = pm.y1(charSequence5, str8, aveVar);
                    }
                    i2 = 0;
                    nkaVar.l(charSequence5, false);
                } else if (w8dVar == null) {
                    i2 = 0;
                } else if (w8dVar.bot) {
                    nkaVar.setTextColor(this.U);
                    if (w8dVar.bot_chat_history || ((textView = this.n) != null && textView.getVisibility() == 0)) {
                        i2 = 0;
                        nkaVar.l(md6.M0(2131752889, r10), false);
                    } else {
                        i2 = 0;
                        nkaVar.l(md6.M0(2131752890, r10), false);
                    }
                } else if (w8dVar.id == yhf.h(i5).e() || (((x9dVar = w8dVar.status) != null && x9dVar.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || rd7.w1(i5).f0.containsKey(Long.valueOf(w8dVar.id)))) {
                    i2 = 0;
                    nkaVar.setTextColor(this.V);
                    nkaVar.l(md6.M0(2131747358, r10), false);
                } else {
                    nkaVar.setTextColor(this.U);
                    i2 = 0;
                    nkaVar.l(md6.d0(i5, w8dVar, r10, r10), false);
                }
                imageView = this.d;
                if (imageView.getVisibility() != 0) {
                    imageView.setVisibility(8);
                    imageView.setImageResource(i2);
                } else {
                    imageView.getVisibility();
                }
                this.S = fileLocation;
                if (w8dVar == null) {
                    id0Var.h(w8dVar, md0Var);
                } else if (jlbVar != null) {
                    id0Var.h(jlbVar, md0Var);
                } else {
                    id0Var.setImageDrawable(md0Var);
                }
                id0Var.setRoundRadius(!this.c0 ? pm.M(12.777778f) : (jlbVar == null || !jlbVar.forum) ? pm.M(24.0f) : pm.M(f));
                fwe.W(nkaVar2, eve.A6, aveVar);
            }
        }
        f = 14.0f;
        nkaVar2.i(r10);
        nkaVar2.setRightDrawableTopPadding(0);
        if (this.M == null) {
        }
        imageView = this.d;
        if (imageView.getVisibility() != 0) {
        }
        this.S = fileLocation;
        if (w8dVar == null) {
        }
        id0Var.setRoundRadius(!this.c0 ? pm.M(12.777778f) : (jlbVar == null || !jlbVar.forum) ? pm.M(24.0f) : pm.M(f));
        fwe.W(nkaVar2, eve.A6, aveVar);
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
        jq7.e().b(this, jq7.r4);
        this.x.a();
        this.w.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.e().n(this, jq7.r4);
        this.x.b();
        this.w.b();
        this.a0.g();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.W) {
            canvas.drawLine(md6.a0 ? 0.0f : pm.M(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (md6.a0 ? pm.M(68.0f) : 0), getMeasuredHeight() - 1, eve.h0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        CheckBoxSquare checkBoxSquare = this.f;
        if (checkBoxSquare == null || checkBoxSquare.getVisibility() != 0) {
            cg2 cg2Var = this.e;
            if (cg2Var != null && cg2Var.getVisibility() == 0) {
                accessibilityNodeInfo.setCheckable(true);
                accessibilityNodeInfo.setChecked(cg2Var.a.q);
                accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            }
        } else {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(checkBoxSquare.h);
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        }
        StringBuilder sb = new StringBuilder();
        nka nkaVar = this.b;
        if (nkaVar != null) {
            CharSequence text = nkaVar.getText();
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
        nka nkaVar2 = this.c;
        if (nkaVar2 != null) {
            CharSequence text3 = nkaVar2.getText();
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
        nka nkaVar = this.b;
        nkaVar.setTextSize(15);
        boolean z = md6.a0;
        nkaVar.setLayoutParams(f2i.d(-1, 20.0f, (z ? 5 : 3) | 48, z ? 30.0f : i + 66, 10.0f, z ? i + 66 : 30.0f, 0.0f));
        nka nkaVar2 = this.c;
        nkaVar2.setTextSize(13);
        boolean z2 = md6.a0;
        nkaVar2.setLayoutParams(f2i.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 30.0f : i + 66, 32.0f, z2 ? i + 66 : 30.0f, 0.0f));
        int M = pm.M(22.0f);
        id0 id0Var = this.a;
        id0Var.setRoundRadius(M);
        boolean z3 = md6.a0;
        id0Var.setLayoutParams(f2i.d(44, 44.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 8, 6.0f, z3 ? i + 8 : 0.0f, 0.0f));
        cg2 cg2Var = this.e;
        if (cg2Var != null) {
            boolean z4 = md6.a0;
            cg2Var.setLayoutParams(f2i.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : i + 37, 32.0f, z4 ? i + 37 : 0.0f, 0.0f));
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
            bai.a(this.y);
            this.y.setImageResource(R.drawable.ic_close_white);
            ImageView imageView3 = this.y;
            int i = eve.u6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            ave aveVar = this.H;
            fwe.s(imageView3, i, aveVar, mode);
            ImageView imageView4 = this.y;
            int i2 = eve.c6;
            fwe.R(imageView4, eve.d0(eve.u0(i2, aveVar), 5, -1), null, fwe.M(i2), aveVar);
            ImageView imageView5 = this.y;
            boolean z = md6.a0;
            addView(imageView5, f2i.d(30, 30.0f, (z ? 3 : 5) | 16, z ? 14.0f : 0.0f, 0.0f, z ? 0.0f : 14.0f, 0.0f));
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

    @Override // xue
    public final void updateColors() {
        try {
            int i = this.U;
            int i2 = this.V;
            ave aveVar = this.H;
            if (!this.e0) {
                this.U = eve.u0(eve.s6, aveVar);
                this.V = eve.u0(eve.Rl, aveVar);
            }
            nka nkaVar = this.c;
            if (nkaVar != null) {
                int textColor = nkaVar.getTextColor();
                if (textColor == i2 && i2 != i) {
                    nkaVar.setTextColor(this.V);
                } else if (textColor == i) {
                    nkaVar.setTextColor(this.U);
                }
            }
            id0 id0Var = this.a;
            if (id0Var != null) {
                id0Var.invalidate();
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public vhf(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
