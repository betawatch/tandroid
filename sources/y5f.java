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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class y5f extends FrameLayout implements uv7, tie {
    public final wie H;
    public final sd0 I;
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
    public final od0 a;
    public final q92 a0;
    public final hua b;
    public long b0;
    public final hua c;
    public boolean c0;
    public final ImageView d;
    public boolean d0;
    public final ji2 e;
    public boolean e0;
    public final CheckBoxSquare f;
    public final ImageView h;
    public final TextView n;
    public final TextView r;
    public Drawable s;
    public final an w;
    public final an x;
    public ImageView y;

    public y5f(int i, int i2, wie wieVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        int i4;
        int i5;
        this.T = b6f.w0;
        this.a0 = new q92((ViewGroup) this, (byte) 3);
        this.H = wieVar;
        if (z2) {
            TextView textView = new TextView(context);
            this.r = textView;
            textView.setGravity(17);
            rh4.w(textView, aje.Bi, wieVar, 1, 14.0f);
            textView.setBackground(sie.f(aje.xi, 14.0f));
            textView.setText(ki6.M0(2131754479, null));
            textView.setPadding(nm.M(17.0f), 0, nm.M(17.0f), 0);
            boolean z3 = ki6.a0;
            addView(textView, nqh.d(-2, 28.0f, (z3 ? 3 : 5) | 48, z3 ? 14.0f : 0.0f, 15.0f, z3 ? 0.0f : 14.0f, 0.0f));
            i3 = (int) Math.ceil((vs8.e(textView, textView.getPaint()) + nm.M(48.0f)) / nm.p);
        } else {
            i3 = 0;
        }
        this.U = aje.u0(aje.s6, wieVar);
        this.V = aje.u0(aje.Rl, wieVar);
        this.I = new sd0((wie) null);
        od0 od0Var = new od0((byte) 10, context, this);
        this.a = od0Var;
        od0Var.setRoundRadius(nm.M(24.0f));
        boolean z4 = ki6.a0;
        addView(od0Var, nqh.d(46, 46.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : i + 7, 6.0f, z4 ? i + 7 : 0.0f, 0.0f));
        setClipChildren(false);
        hua huaVar = new hua(context);
        this.b = huaVar;
        cke.W(huaVar, aje.A6, wieVar);
        huaVar.setTypeface(nm.o());
        huaVar.setTextSize(16);
        huaVar.setGravity((ki6.a0 ? 5 : 3) | 48);
        boolean z5 = ki6.a0;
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
        addView(huaVar, nqh.d(-1, 20.0f, i6, f, 10.0f, i5, 0.0f));
        this.w = new an(nm.M(20.0f), huaVar);
        this.x = new an(nm.M(20.0f), huaVar);
        hua huaVar2 = new hua(context);
        this.c = huaVar2;
        huaVar2.setTextSize(15);
        huaVar2.setGravity((ki6.a0 ? 5 : 3) | 48);
        boolean z6 = ki6.a0;
        addView(huaVar2, nqh.d(-1, 20.0f, (z6 ? 5 : 3) | 48, z6 ? i3 + 28 : i + 64, 32.0f, z6 ? i + 64 : i3 + 28, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i7 = aje.g6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        cke.s(imageView, i7, wieVar, mode);
        imageView.setVisibility(8);
        boolean z7 = ki6.a0;
        addView(imageView, nqh.d(-2, -2.0f, (z7 ? 5 : 3) | 16, z7 ? 0.0f : 16.0f, 0.0f, z7 ? 16.0f : 0.0f, 0.0f));
        if (i2 == 2) {
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
            this.f = checkBoxSquare;
            boolean z8 = ki6.a0;
            addView(checkBoxSquare, nqh.d(18, 18.0f, (z8 ? 3 : 5) | 16, z8 ? 19.0f : 0.0f, 0.0f, z8 ? 0.0f : 19.0f, 0.0f));
        } else if (i2 == 1) {
            ji2 ji2Var = new ji2(21, wieVar, context);
            this.e = ji2Var;
            ji2Var.setDrawUnchecked(false);
            ji2Var.setDrawBackgroundAsArc(3);
            ji2Var.b(-1, aje.X5, aje.e7);
            boolean z9 = ki6.a0;
            addView(ji2Var, nqh.d(24, 24.0f, (z9 ? 5 : 3) | 48, z9 ? 0.0f : i + 24, 36.0f, z9 ? i + 24 : 0.0f, 0.0f));
        } else if (i2 == 3) {
            ImageView imageView2 = new ImageView(context);
            this.h = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.account_check);
            cke.s(imageView2, aje.xi, wieVar, mode);
            imageView2.setVisibility(8);
            boolean z10 = ki6.a0;
            addView(imageView2, nqh.d(24, 24.0f, (z10 ? 3 : 5) | 16, z10 ? i + 10 : 0.0f, 0.0f, z10 ? 0.0f : i + 10, 0.0f));
        }
        if (z) {
            TextView textView2 = new TextView(context);
            this.n = textView2;
            cxh.b(textView2, 0.05f, 1.2f);
            textView2.setTextSize(1, 14.0f);
            cke.X(textView2, aje.di, wieVar);
            textView2.setImportantForAccessibility(2);
            boolean z11 = ki6.a0;
            addView(textView2, nqh.d(-2, -2.0f, (z11 ? (byte) 3 : (byte) 5) | 48, z11 ? 23.0f : 0.0f, 10.0f, z11 ? 0.0f : 23.0f, 0.0f));
        }
        setFocusable(true);
    }

    public final void a(String str, boolean z, boolean z2, boolean z3, View.OnClickListener onClickListener) {
        TextView textView = this.n;
        if (textView == null) {
            return;
        }
        int i = z2 ? aje.mi : z ? aje.li : (z3 && TextUtils.isEmpty(str)) ? aje.xi : aje.Wd;
        wie wieVar = this.H;
        int u0 = aje.u0(i, wieVar);
        cke.X(textView, i, wieVar);
        if (z || z2) {
            textView.setText(str);
            textView.setPadding(nm.M(6.0f), nm.M(0.66f), nm.M(6.0f), nm.M(1.0f));
            textView.setTranslationX(nm.M(6.0f));
            ShapeDrawable Z = aje.Z(nm.M(32.0f), aje.q1(0.12f, u0));
            yje K = cke.K(0.12f, i);
            textView.setBackground(Z);
            cke.j(textView, Z, K, null, wieVar);
            textView.setOnClickListener(onClickListener);
        } else if (z3 && TextUtils.isEmpty(str)) {
            textView.setText(ki6.M0(2131754375, null));
            textView.setPadding(nm.M(6.0f), nm.M(0.66f), nm.M(6.0f), nm.M(1.0f));
            textView.setTranslationX(nm.M(6.0f));
            wu9 W = aje.W(aje.q1(0.12f, u0), nm.M(32.0f), nm.M(32.0f));
            yje K2 = cke.K(0.12f, i);
            textView.setBackground(W);
            cke.j(textView, W, null, K2, wieVar);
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

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.s6));
        hashSet.add(Integer.valueOf(aje.Rl));
        hashSet.add(Integer.valueOf(aje.X5));
        hashSet.add(Integer.valueOf(aje.e7));
        hashSet.add(Integer.valueOf(aje.mi));
        hashSet.add(Integer.valueOf(aje.li));
        hashSet.add(Integer.valueOf(aje.Wd));
    }

    public final void b(int i, int i2) {
        int i3;
        float f;
        od0 od0Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) od0Var.getLayoutParams();
        layoutParams.leftMargin = nm.M(ki6.a0 ? 0.0f : i + 7);
        layoutParams.rightMargin = nm.M(ki6.a0 ? i + 7 : 0.0f);
        od0Var.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        boolean z = ki6.a0;
        CheckBoxSquare checkBoxSquare = this.f;
        if (z) {
            i3 = (checkBoxSquare != null ? 18 : 0) + 28;
        } else {
            i3 = i + 64 + i2;
        }
        layoutParams2.leftMargin = nm.M(i3);
        if (ki6.a0) {
            f = i + 64 + i2;
        } else {
            f = (checkBoxSquare != null ? 18 : 0) + 28;
        }
        layoutParams2.rightMargin = nm.M(f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams3.leftMargin = nm.M(ki6.a0 ? 28.0f : i + 64 + i2);
        layoutParams3.rightMargin = nm.M(ki6.a0 ? i + 64 + i2 : 28.0f);
        ji2 ji2Var = this.e;
        if (ji2Var != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ji2Var.getLayoutParams();
            layoutParams4.leftMargin = nm.M(ki6.a0 ? 0.0f : i + 32 + i2);
            layoutParams4.rightMargin = nm.M(ki6.a0 ? i + 32 + i2 : 0.0f);
        }
    }

    public final void c(boolean z, boolean z2) {
        ji2 ji2Var = this.e;
        if (ji2Var != null) {
            if (ji2Var.getVisibility() != 0) {
                ji2Var.setVisibility(0);
            }
            ji2Var.a(z, z2);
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

    public final void d(qzc qzcVar, boolean z) {
        e(qzcVar, null, null, z);
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.r4) {
            this.b.invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.c0 && view == this.a) {
            ru3.a(canvas, aje.P0, (view.getWidth() / 2.0f) + view.getX(), (view.getHeight() / 2.0f) + view.getY(), view.getHeight());
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(Object obj, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        hua huaVar = this.b;
        if (obj == null && charSequence == null && charSequence2 == null) {
            this.M = null;
            this.L = null;
            this.J = false;
            this.K = null;
            huaVar.l("", false);
            this.c.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.M = charSequence2;
        if (charSequence != null && huaVar != null) {
            try {
                charSequence = nz3.m(charSequence, huaVar.getPaint().getFontMetricsInt(), false, null, 0);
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

    public final void f(ky7 ky7Var, CharSequence charSequence, boolean z) {
        String M0;
        Object b2;
        boolean z2 = ky7Var.e;
        int i = this.T;
        if (z2) {
            M0 = ky7Var.c <= 0 ? ky7Var.f ? ki6.M0(2131747605, null) : ki6.M0(2131747606, null) : ki6.M0(2131747610, null);
        } else {
            boolean z3 = ky7Var.b;
            int i2 = ky7Var.c;
            int i3 = ky7Var.a;
            int i4 = 2131747421;
            if (i2 != 3 || i3 == Integer.MAX_VALUE) {
                if (i2 != 0 && i2 != 1) {
                    i4 = 2131747466;
                } else if (z3) {
                    M0 = ki6.M0(2131747483, null);
                }
                M0 = ki6.M0(i4, null);
            } else {
                int currentTime = i3 - ConnectionsManager.getInstance(i).getCurrentTime();
                M0 = currentTime <= 0 ? z3 ? ki6.M0(2131747483, null) : ki6.M0(2131747421, null) : currentTime < 3600 ? ki6.a0("WillUnmuteIn", null, 2131742211, ki6.G(currentTime / 60, "Minutes", new Object[0])) : currentTime < 86400 ? ki6.a0("WillUnmuteIn", null, 2131742211, ki6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0])) : currentTime < 31536000 ? ki6.a0("WillUnmuteIn", null, 2131742211, ki6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])) : null;
            }
            if (M0 == null) {
                M0 = ki6.M0(2131747459, null);
            }
            if (ky7Var.f) {
                M0 = M0.concat(", Auto");
            }
        }
        if (fj3.B(ky7Var.d)) {
            TLRPC.EncryptedChat c1 = gj7.w1(i).c1(Integer.valueOf((int) (ky7Var.d & 4294967295L)));
            if (c1 == null || (b2 = gj7.w1(i).b2(Long.valueOf(c1.user_id))) == null) {
                return;
            }
            e(b2, charSequence, M0, false);
            return;
        }
        if (fj3.D(ky7Var.d)) {
            Object b22 = gj7.w1(i).b2(Long.valueOf(ky7Var.d));
            if (b22 != null) {
                e(b22, charSequence, M0, z);
                return;
            }
            return;
        }
        Object O0 = gj7.w1(i).O0(Long.valueOf(-ky7Var.d));
        if (O0 != null) {
            e(O0, charSequence, M0, z);
        }
    }

    public final void g(int i, d3f d3fVar, boolean z) {
        CharSequence M0;
        long j = d3fVar.y;
        if (j > 0) {
            qzc b2 = gj7.w1(i).b2(Long.valueOf(j));
            String p = n6f.p(b2);
            if (b2 != null) {
                e(b2, null, !TextUtils.isEmpty(p) ? h50.i("@", p) : b2.bot ? ki6.M0(2131753111, null) : b2.contact ? ki6.M0(2131750715, null) : ki6.M0(2131750642, null), z);
                return;
            }
            return;
        }
        tub O0 = gj7.w1(i).O0(Long.valueOf(-j));
        if (O0 != null) {
            if (O0.participants_count != 0) {
                boolean V = pe2.V(O0);
                int i2 = O0.participants_count;
                M0 = V ? ki6.H(',', "Subscribers", i2) : ki6.H(',', "Members", i2);
            } else {
                M0 = !pe2.t0(O0) ? (!pe2.T(O0) || O0.megagroup) ? ki6.M0(2131748280, null) : ki6.M0(2131752258, null) : (!pe2.T(O0) || O0.megagroup) ? ki6.M0(2131748277, null) : ki6.M0(2131752247, null);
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
            i += nm.M(6.0f);
        }
        if (ki6.a0) {
            i3 = i;
            i2 = 0;
        } else {
            i2 = i;
            i3 = 0;
        }
        this.b.setPadding(i3, 0, i2, 0);
        if (z) {
            if (ki6.a0) {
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
        qzc qzcVar;
        tub tubVar;
        TLRPC.FileLocation fileLocation;
        String str;
        ?? r10;
        sd0 sd0Var;
        boolean z;
        String str2;
        boolean z2;
        float f;
        int i2;
        n0d n0dVar;
        TextView textView;
        ImageView imageView;
        boolean z3;
        String str3;
        boolean z4;
        TLRPC.FileLocation fileLocation2;
        this.b0 = 0L;
        this.c0 = false;
        Object obj = this.K;
        if (obj instanceof qzc) {
            qzcVar = (qzc) obj;
            TLRPC.UserProfilePhoto userProfilePhoto = qzcVar.photo;
            TLRPC.FileLocation fileLocation3 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            this.b0 = qzcVar.id;
            fileLocation = fileLocation3;
            tubVar = null;
        } else if (obj instanceof tub) {
            tub tubVar2 = (tub) obj;
            TLRPC.ChatPhoto chatPhoto = tubVar2.photo;
            TLRPC.FileLocation fileLocation4 = chatPhoto != null ? chatPhoto.photo_small : null;
            this.b0 = tubVar2.id;
            this.c0 = pe2.Y(tubVar2);
            fileLocation = fileLocation4;
            tubVar = tubVar2;
            qzcVar = null;
        } else {
            qzcVar = null;
            tubVar = null;
            fileLocation = null;
        }
        String str4 = "";
        if (i != 0) {
            int i3 = gj7.A5;
            boolean z5 = (i & 2) != 0 && ((fileLocation2 = this.S) == null ? fileLocation != null : !(fileLocation != null && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.local_id == fileLocation.local_id));
            if (qzcVar != null && !z5 && (i & 4) != 0) {
                n0d n0dVar2 = qzcVar.status;
                if ((n0dVar2 != null ? n0dVar2.expires : 0) != this.R) {
                    z5 = true;
                }
            }
            if (z5 || this.L != null || this.Q == null || (i & 1) == 0) {
                str3 = null;
                z4 = z5;
            } else {
                if (qzcVar != null) {
                    str3 = nm.G2(nm.E2(n6f.r(qzcVar)));
                } else {
                    str3 = nm.G2(nm.E2(tubVar == null ? "" : tubVar.title));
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
        od0 od0Var = this.a;
        hua huaVar = this.c;
        hua huaVar2 = this.b;
        sd0 sd0Var2 = this.I;
        if (z6) {
            ((FrameLayout.LayoutParams) huaVar2.getLayoutParams()).topMargin = nm.M(19.0f);
            String str5 = (String) this.K;
            str5.getClass();
            switch (str5) {
                case "archived":
                    sd0Var2.f(11);
                    break;
                case "groups":
                    sd0Var2.f(6);
                    break;
                case "non_contacts":
                    sd0Var2.f(5);
                    break;
                case "contacts":
                    sd0Var2.f(4);
                    break;
                case "new_chats":
                    sd0Var2.f(24);
                    break;
                case "bots":
                    sd0Var2.f(8);
                    break;
                case "read":
                    sd0Var2.f(10);
                    break;
                case "muted":
                    sd0Var2.f(9);
                    break;
                case "existing_chats":
                    sd0Var2.f(23);
                    break;
                case "channels":
                    sd0Var2.f(7);
                    break;
            }
            od0Var.p(null, "50_50", sd0Var2);
            this.M = "";
            sd0Var = sd0Var2;
            r10 = 0;
        } else {
            ((FrameLayout.LayoutParams) huaVar2.getLayoutParams()).topMargin = nm.M(10.0f);
            if (qzcVar == null) {
                r10 = 0;
                z = false;
                r10 = 0;
                if (tubVar != null) {
                    sd0Var2.o(tubVar);
                } else {
                    CharSequence charSequence = this.L;
                    int i4 = this.N;
                    if (charSequence != null) {
                        String charSequence2 = charSequence.toString();
                        sd0Var = sd0Var2;
                        sd0Var.j(i4, charSequence2, null, null);
                    } else {
                        sd0Var = sd0Var2;
                        sd0Var.j(i4, "#", null, null);
                    }
                }
            } else {
                if (this.O && n6f.D(qzcVar)) {
                    huaVar2.l(ki6.M0(2131745463, null), true);
                    huaVar.l(null, false);
                    sd0Var2.f(1);
                    od0Var.m(null, "50_50", sd0Var2, qzcVar);
                    ((FrameLayout.LayoutParams) huaVar2.getLayoutParams()).topMargin = nm.M(19.0f);
                    return;
                }
                z = false;
                z = false;
                sd0Var2.p(qzcVar);
                n0d n0dVar3 = qzcVar.status;
                if (n0dVar3 != null) {
                    this.R = n0dVar3.expires;
                } else {
                    this.R = 0;
                }
            }
            sd0Var = sd0Var2;
            r10 = z;
        }
        CharSequence charSequence3 = this.L;
        wie wieVar = this.H;
        if (charSequence3 != null) {
            this.Q = r10;
            String str6 = this.P;
            if (str6 != null) {
                charSequence3 = nm.y1(charSequence3, str6, wieVar);
            }
            if (charSequence3 != null) {
                try {
                    z3 = false;
                    try {
                        charSequence3 = nz3.m(charSequence3, huaVar2.getPaint().getFontMetricsInt(), false, r10, 0);
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                }
                huaVar2.l(charSequence3, z3);
            }
            z3 = false;
            huaVar2.l(charSequence3, z3);
        } else {
            if (qzcVar != null) {
                String r = str == null ? n6f.r(qzcVar) : nm.G2(nm.E2(str));
                this.Q = r;
                str2 = r;
            } else if (tubVar != null) {
                if (str == null) {
                    str = tubVar.title;
                }
                String G2 = nm.G2(nm.E2(str));
                this.Q = G2;
                str2 = G2;
            } else {
                this.Q = "";
                str2 = str4;
            }
            String str7 = this.P;
            CharSequence charSequence4 = str2;
            if (str7 != null) {
                charSequence4 = nm.y1(str2, str7, wieVar);
            }
            if (charSequence4 != null) {
                try {
                    z2 = false;
                    try {
                        charSequence4 = nz3.m(charSequence4, huaVar2.getPaint().getFontMetricsInt(), false, r10, 0);
                    } catch (Exception unused3) {
                    }
                } catch (Exception unused4) {
                }
                huaVar2.l(charSequence4, z2);
            }
            z2 = false;
            huaVar2.l(charSequence4, z2);
        }
        long c = qzcVar != null ? fj3.c(qzcVar) : tubVar != null ? fj3.c(tubVar) : 0L;
        an anVar = this.w;
        if (c == 0) {
            anVar.g(r10, false);
            huaVar2.setLeftDrawable((Drawable) r10);
        } else {
            anVar.j(c, false);
            anVar.k(Integer.valueOf(aje.u0(aje.t9, wieVar)));
            huaVar2.setLeftDrawable(anVar);
        }
        int i5 = this.T;
        if (qzcVar != null) {
            gj7.w1(i5);
            if (gj7.J2(qzcVar) && !gj7.w1(i5).T3()) {
                if (fj3.f(qzcVar.emoji_status) != 0) {
                    long f2 = fj3.f(qzcVar.emoji_status);
                    an anVar2 = this.x;
                    f = 14.0f;
                    anVar2.j(f2, false);
                    anVar2.k(Integer.valueOf(aje.u0(aje.t9, wieVar)));
                    huaVar2.i(anVar2);
                } else {
                    f = 14.0f;
                    if (this.s == null) {
                        this.s = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                        rj3 rj3Var = new rj3(this.s, nm.M(14.0f), nm.M(14.0f), (byte) 2);
                        this.s = rj3Var;
                        cke.x(this, rj3Var, aje.t9, wieVar, PorterDuff.Mode.MULTIPLY);
                    }
                    huaVar2.i(this.s);
                }
                huaVar2.setRightDrawableTopPadding(-nm.M(0.5f));
                if (this.M == null) {
                    huaVar.setTextColor(this.U);
                    CharSequence charSequence5 = this.M;
                    String str8 = this.P;
                    if (str8 != null) {
                        charSequence5 = nm.y1(charSequence5, str8, wieVar);
                    }
                    i2 = 0;
                    huaVar.l(charSequence5, false);
                } else if (qzcVar == null) {
                    i2 = 0;
                } else if (qzcVar.bot) {
                    huaVar.setTextColor(this.U);
                    if (qzcVar.bot_chat_history || ((textView = this.n) != null && textView.getVisibility() == 0)) {
                        i2 = 0;
                        huaVar.l(ki6.M0(2131752889, r10), false);
                    } else {
                        i2 = 0;
                        huaVar.l(ki6.M0(2131752890, r10), false);
                    }
                } else if (qzcVar.id == b6f.h(i5).e() || (((n0dVar = qzcVar.status) != null && n0dVar.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || gj7.w1(i5).f0.containsKey(Long.valueOf(qzcVar.id)))) {
                    i2 = 0;
                    huaVar.setTextColor(this.V);
                    huaVar.l(ki6.M0(2131747391, r10), false);
                } else {
                    huaVar.setTextColor(this.U);
                    i2 = 0;
                    huaVar.l(ki6.d0(i5, qzcVar, r10, r10), false);
                }
                imageView = this.d;
                if (imageView.getVisibility() != 0) {
                    imageView.setVisibility(8);
                    imageView.setImageResource(i2);
                } else {
                    imageView.getVisibility();
                }
                this.S = fileLocation;
                if (qzcVar == null) {
                    od0Var.g(qzcVar, sd0Var);
                } else if (tubVar != null) {
                    od0Var.g(tubVar, sd0Var);
                } else {
                    od0Var.setImageDrawable(sd0Var);
                }
                od0Var.setRoundRadius(!this.c0 ? nm.M(12.777778f) : (tubVar == null || !tubVar.forum) ? nm.M(24.0f) : nm.M(f));
                cke.W(huaVar2, aje.A6, wieVar);
            }
        }
        f = 14.0f;
        huaVar2.i(r10);
        huaVar2.setRightDrawableTopPadding(0);
        if (this.M == null) {
        }
        imageView = this.d;
        if (imageView.getVisibility() != 0) {
        }
        this.S = fileLocation;
        if (qzcVar == null) {
        }
        od0Var.setRoundRadius(!this.c0 ? nm.M(12.777778f) : (tubVar == null || !tubVar.forum) ? nm.M(24.0f) : nm.M(f));
        cke.W(huaVar2, aje.A6, wieVar);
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
        yv7.e().b(this, yv7.r4);
        this.x.a();
        this.w.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.e().n(this, yv7.r4);
        this.x.b();
        this.w.b();
        this.a0.g();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.W) {
            canvas.drawLine(ki6.a0 ? 0.0f : nm.M(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ki6.a0 ? nm.M(68.0f) : 0), getMeasuredHeight() - 1, aje.h0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        CheckBoxSquare checkBoxSquare = this.f;
        if (checkBoxSquare == null || checkBoxSquare.getVisibility() != 0) {
            ji2 ji2Var = this.e;
            if (ji2Var != null && ji2Var.getVisibility() == 0) {
                accessibilityNodeInfo.setCheckable(true);
                accessibilityNodeInfo.setChecked(ji2Var.a.q);
                accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            }
        } else {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(checkBoxSquare.h);
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        }
        StringBuilder sb = new StringBuilder();
        hua huaVar = this.b;
        if (huaVar != null) {
            CharSequence text = huaVar.getText();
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
        hua huaVar2 = this.c;
        if (huaVar2 != null) {
            CharSequence text3 = huaVar2.getText();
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(this.d0 ? 56.0f : 58.0f) + (this.W ? 1 : 0), TLObject.FLAG_30));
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
        hua huaVar = this.b;
        huaVar.setTextSize(15);
        boolean z = ki6.a0;
        huaVar.setLayoutParams(nqh.d(-1, 20.0f, (z ? 5 : 3) | 48, z ? 30.0f : i + 66, 10.0f, z ? i + 66 : 30.0f, 0.0f));
        hua huaVar2 = this.c;
        huaVar2.setTextSize(13);
        boolean z2 = ki6.a0;
        huaVar2.setLayoutParams(nqh.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 30.0f : i + 66, 32.0f, z2 ? i + 66 : 30.0f, 0.0f));
        int M = nm.M(22.0f);
        od0 od0Var = this.a;
        od0Var.setRoundRadius(M);
        boolean z3 = ki6.a0;
        od0Var.setLayoutParams(nqh.d(44, 44.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 8, 6.0f, z3 ? i + 8 : 0.0f, 0.0f));
        ji2 ji2Var = this.e;
        if (ji2Var != null) {
            boolean z4 = ki6.a0;
            ji2Var.setLayoutParams(nqh.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : i + 37, 32.0f, z4 ? i + 37 : 0.0f, 0.0f));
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
            cxh.a(this.y);
            this.y.setImageResource(R.drawable.ic_close_white);
            ImageView imageView3 = this.y;
            int i = aje.u6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            wie wieVar = this.H;
            cke.s(imageView3, i, wieVar, mode);
            ImageView imageView4 = this.y;
            int i2 = aje.c6;
            cke.R(imageView4, aje.d0(aje.u0(i2, wieVar), 5, -1), null, cke.M(i2), wieVar);
            ImageView imageView5 = this.y;
            boolean z = ki6.a0;
            addView(imageView5, nqh.d(30, 30.0f, (z ? 3 : 5) | 16, z ? 14.0f : 0.0f, 0.0f, z ? 0.0f : 14.0f, 0.0f));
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

    @Override // tie
    public final void updateColors() {
        try {
            int i = this.U;
            int i2 = this.V;
            wie wieVar = this.H;
            if (!this.e0) {
                this.U = aje.u0(aje.s6, wieVar);
                this.V = aje.u0(aje.Rl, wieVar);
            }
            hua huaVar = this.c;
            if (huaVar != null) {
                int textColor = huaVar.getTextColor();
                if (textColor == i2 && i2 != i) {
                    huaVar.setTextColor(this.V);
                } else if (textColor == i) {
                    huaVar.setTextColor(this.U);
                }
            }
            od0 od0Var = this.a;
            if (od0Var != null) {
                od0Var.invalidate();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public y5f(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
