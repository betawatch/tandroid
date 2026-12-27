// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class xde extends FrameLayout implements m28, ypd {
    public final bqd H;
    public final je0 I;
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
    public final ee0 a;
    public final qb2 a0;
    public final j4b b;
    public long b0;
    public final j4b c;
    public boolean c0;
    public final ImageView d;
    public boolean d0;
    public final vk2 e;
    public boolean e0;
    public final CheckBoxSquare f;
    public final ImageView h;
    public final TextView n;
    public final TextView r;
    public Drawable s;
    public final nn w;
    public final nn x;
    public ImageView y;

    public xde(int i, int i2, bqd bqdVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        int i4;
        int i5;
        this.T = aee.w0;
        this.a0 = new qb2(this);
        this.H = bqdVar;
        if (z2) {
            TextView textView = new TextView(context);
            this.r = textView;
            textView.setGravity(17);
            jl4.w(textView, fqd.Bi, bqdVar, 1, 14.0f);
            textView.setBackground(xpd.f(fqd.xi, 14.0f));
            textView.setText(oo6.M0(2131754479, null));
            textView.setPadding(an.M(17.0f), 0, an.M(17.0f), 0);
            boolean z3 = oo6.a0;
            addView(textView, hyg.d(-2, 28.0f, (z3 ? 3 : 5) | 48, z3 ? 14.0f : 0.0f, 15.0f, z3 ? 0.0f : 14.0f, 0.0f));
            i3 = (int) Math.ceil((g09.e(textView, textView.getPaint()) + an.M(48.0f)) / an.p);
        } else {
            i3 = 0;
        }
        this.U = fqd.u0(fqd.s6, bqdVar);
        this.V = fqd.u0(fqd.Rl, bqdVar);
        this.I = new je0((bqd) null);
        ee0 ee0Var = new ee0((byte) 10, context, this);
        this.a = ee0Var;
        ee0Var.setRoundRadius(an.M(24.0f));
        boolean z4 = oo6.a0;
        addView(ee0Var, hyg.d(46, 46.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : i + 7, 6.0f, z4 ? i + 7 : 0.0f, 0.0f));
        setClipChildren(false);
        j4b j4bVar = new j4b(context);
        this.b = j4bVar;
        hrd.W(j4bVar, fqd.A6, bqdVar);
        j4bVar.setTypeface(an.o());
        j4bVar.setTextSize(16);
        j4bVar.setGravity((oo6.a0 ? 5 : 3) | 48);
        boolean z5 = oo6.a0;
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
        addView(j4bVar, hyg.d(-1, 20.0f, i6, f, 10.0f, i5, 0.0f));
        this.w = new nn(an.M(20.0f), j4bVar);
        this.x = new nn(an.M(20.0f), j4bVar);
        j4b j4bVar2 = new j4b(context);
        this.c = j4bVar2;
        j4bVar2.setTextSize(15);
        j4bVar2.setGravity((oo6.a0 ? 5 : 3) | 48);
        boolean z6 = oo6.a0;
        addView(j4bVar2, hyg.d(-1, 20.0f, (z6 ? 5 : 3) | 48, z6 ? i3 + 28 : i + 64, 32.0f, z6 ? i + 64 : i3 + 28, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i7 = fqd.g6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hrd.s(imageView, i7, bqdVar, mode);
        imageView.setVisibility(8);
        boolean z7 = oo6.a0;
        addView(imageView, hyg.d(-2, -2.0f, (z7 ? 5 : 3) | 16, z7 ? 0.0f : 16.0f, 0.0f, z7 ? 16.0f : 0.0f, 0.0f));
        if (i2 == 2) {
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
            this.f = checkBoxSquare;
            boolean z8 = oo6.a0;
            addView(checkBoxSquare, hyg.d(18, 18.0f, (z8 ? 3 : 5) | 16, z8 ? 19.0f : 0.0f, 0.0f, z8 ? 0.0f : 19.0f, 0.0f));
        } else if (i2 == 1) {
            vk2 vk2Var = new vk2(21, bqdVar, context);
            this.e = vk2Var;
            vk2Var.setDrawUnchecked(false);
            vk2Var.setDrawBackgroundAsArc(3);
            vk2Var.b(-1, fqd.X5, fqd.e7);
            boolean z9 = oo6.a0;
            addView(vk2Var, hyg.d(24, 24.0f, (z9 ? 5 : 3) | 48, z9 ? 0.0f : i + 24, 36.0f, z9 ? i + 24 : 0.0f, 0.0f));
        } else if (i2 == 3) {
            ImageView imageView2 = new ImageView(context);
            this.h = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.account_check);
            hrd.s(imageView2, fqd.xi, bqdVar, mode);
            imageView2.setVisibility(8);
            boolean z10 = oo6.a0;
            addView(imageView2, hyg.d(24, 24.0f, (z10 ? 3 : 5) | 16, z10 ? i + 10 : 0.0f, 0.0f, z10 ? 0.0f : i + 10, 0.0f));
        }
        if (z) {
            TextView textView2 = new TextView(context);
            this.n = textView2;
            y4h.b(textView2, 0.05f, 1.2f);
            textView2.setTextSize(1, 14.0f);
            hrd.X(textView2, fqd.di, bqdVar);
            textView2.setImportantForAccessibility(2);
            boolean z11 = oo6.a0;
            addView(textView2, hyg.d(-2, -2.0f, (z11 ? 3 : 5) | 48, z11 ? 23.0f : 0.0f, 10.0f, z11 ? 0.0f : 23.0f, 0.0f));
        }
        setFocusable(true);
    }

    public final void a(String str, boolean z, boolean z2, boolean z3, View.OnClickListener onClickListener) {
        TextView textView = this.n;
        if (textView == null) {
            return;
        }
        int i = z2 ? fqd.mi : z ? fqd.li : (z3 && TextUtils.isEmpty(str)) ? fqd.xi : fqd.Wd;
        bqd bqdVar = this.H;
        int u0 = fqd.u0(i, bqdVar);
        hrd.X(textView, i, bqdVar);
        if (z || z2) {
            textView.setText(str);
            textView.setPadding(an.M(6.0f), an.M(0.66f), an.M(6.0f), an.M(1.0f));
            textView.setTranslationX(an.M(6.0f));
            ShapeDrawable Z = fqd.Z(an.M(32.0f), fqd.q1(0.12f, u0));
            drd K = hrd.K(0.12f, i);
            textView.setBackground(Z);
            hrd.j(textView, Z, K, null, bqdVar);
            textView.setOnClickListener(onClickListener);
        } else if (z3 && TextUtils.isEmpty(str)) {
            textView.setText(oo6.M0(2131754375, null));
            textView.setPadding(an.M(6.0f), an.M(0.66f), an.M(6.0f), an.M(1.0f));
            textView.setTranslationX(an.M(6.0f));
            f3a W = fqd.W(fqd.q1(0.12f, u0), an.M(32.0f), an.M(32.0f));
            drd K2 = hrd.K(0.12f, i);
            textView.setBackground(W);
            hrd.j(textView, W, null, K2, bqdVar);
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

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.s6));
        hashSet.add(Integer.valueOf(fqd.Rl));
        hashSet.add(Integer.valueOf(fqd.X5));
        hashSet.add(Integer.valueOf(fqd.e7));
        hashSet.add(Integer.valueOf(fqd.mi));
        hashSet.add(Integer.valueOf(fqd.li));
        hashSet.add(Integer.valueOf(fqd.Wd));
    }

    public final void b(int i, int i2) {
        int i3;
        float f;
        ee0 ee0Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ee0Var.getLayoutParams();
        layoutParams.leftMargin = an.M(oo6.a0 ? 0.0f : i + 7);
        layoutParams.rightMargin = an.M(oo6.a0 ? i + 7 : 0.0f);
        ee0Var.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        boolean z = oo6.a0;
        CheckBoxSquare checkBoxSquare = this.f;
        if (z) {
            i3 = (checkBoxSquare != null ? 18 : 0) + 28;
        } else {
            i3 = i + 64 + i2;
        }
        layoutParams2.leftMargin = an.M(i3);
        if (oo6.a0) {
            f = i + 64 + i2;
        } else {
            f = (checkBoxSquare != null ? 18 : 0) + 28;
        }
        layoutParams2.rightMargin = an.M(f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams3.leftMargin = an.M(oo6.a0 ? 28.0f : i + 64 + i2);
        layoutParams3.rightMargin = an.M(oo6.a0 ? i + 64 + i2 : 28.0f);
        vk2 vk2Var = this.e;
        if (vk2Var != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) vk2Var.getLayoutParams();
            layoutParams4.leftMargin = an.M(oo6.a0 ? 0.0f : i + 32 + i2);
            layoutParams4.rightMargin = an.M(oo6.a0 ? i + 32 + i2 : 0.0f);
        }
    }

    public final void c(boolean z, boolean z2) {
        vk2 vk2Var = this.e;
        if (vk2Var != null) {
            if (vk2Var.getVisibility() != 0) {
                vk2Var.setVisibility(0);
            }
            vk2Var.a(z, z2);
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

    public final void d(Object obj, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        j4b j4bVar = this.b;
        if (obj == null && charSequence == null && charSequence2 == null) {
            this.M = null;
            this.L = null;
            this.J = false;
            this.K = null;
            j4bVar.l("", false);
            this.c.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.M = charSequence2;
        if (charSequence != null && j4bVar != null) {
            try {
                charSequence = o24.m(charSequence, j4bVar.getPaint().getFontMetricsInt(), false, null, 0);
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

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.r4) {
            this.b.invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.c0 && view == this.a) {
            rx3.a(canvas, fqd.P0, (view.getWidth() / 2.0f) + view.getX(), (view.getHeight() / 2.0f) + view.getY(), view.getHeight());
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(TLRPC.User user, boolean z) {
        d(user, null, null, z);
    }

    public final void f(c58 c58Var, CharSequence charSequence, boolean z) {
        String M0;
        Object b2;
        boolean z2 = c58Var.e;
        int i = this.T;
        if (z2) {
            M0 = c58Var.c <= 0 ? c58Var.f ? oo6.M0(2131747605, null) : oo6.M0(2131747606, null) : oo6.M0(2131747610, null);
        } else {
            boolean z3 = c58Var.b;
            int i2 = c58Var.c;
            int i3 = c58Var.a;
            int i4 = 2131747421;
            if (i2 != 3 || i3 == Integer.MAX_VALUE) {
                if (i2 != 0 && i2 != 1) {
                    i4 = 2131747466;
                } else if (z3) {
                    M0 = oo6.M0(2131747483, null);
                }
                M0 = oo6.M0(i4, null);
            } else {
                int currentTime = i3 - ConnectionsManager.getInstance(i).getCurrentTime();
                M0 = currentTime <= 0 ? z3 ? oo6.M0(2131747483, null) : oo6.M0(2131747421, null) : currentTime < 3600 ? oo6.a0("WillUnmuteIn", null, 2131742211, oo6.G(currentTime / 60, "Minutes", new Object[0])) : currentTime < 86400 ? oo6.a0("WillUnmuteIn", null, 2131742211, oo6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0])) : currentTime < 31536000 ? oo6.a0("WillUnmuteIn", null, 2131742211, oo6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])) : null;
            }
            if (M0 == null) {
                M0 = oo6.M0(2131747459, null);
            }
            if (c58Var.f) {
                M0 = M0.concat(", Auto");
            }
        }
        if (cm3.B(c58Var.d)) {
            TLRPC.EncryptedChat c1 = wp7.w1(i).c1(Integer.valueOf((int) (c58Var.d & 4294967295L)));
            if (c1 == null || (b2 = wp7.w1(i).b2(Long.valueOf(c1.user_id))) == null) {
                return;
            }
            d(b2, charSequence, M0, false);
            return;
        }
        if (cm3.D(c58Var.d)) {
            Object b22 = wp7.w1(i).b2(Long.valueOf(c58Var.d));
            if (b22 != null) {
                d(b22, charSequence, M0, z);
                return;
            }
            return;
        }
        Object O0 = wp7.w1(i).O0(Long.valueOf(-c58Var.d));
        if (O0 != null) {
            d(O0, charSequence, M0, z);
        }
    }

    public final void g(int i, zae zaeVar, boolean z) {
        CharSequence M0;
        long j = zaeVar.y;
        if (j > 0) {
            TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(j));
            String p = nee.p(b2);
            if (b2 != null) {
                d(b2, null, !TextUtils.isEmpty(p) ? w50.i("@", p) : b2.bot ? oo6.M0(2131753111, null) : b2.contact ? oo6.M0(2131750715, null) : oo6.M0(2131750642, null), z);
                return;
            }
            return;
        }
        TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(-j));
        if (O0 != null) {
            if (O0.participants_count != 0) {
                boolean V = xg2.V(O0);
                int i2 = O0.participants_count;
                M0 = V ? oo6.H(',', "Subscribers", i2) : oo6.H(',', "Members", i2);
            } else {
                M0 = !xg2.t0(O0) ? (!xg2.T(O0) || O0.megagroup) ? oo6.M0(2131748280, null) : oo6.M0(2131752258, null) : (!xg2.T(O0) || O0.megagroup) ? oo6.M0(2131748277, null) : oo6.M0(2131752247, null);
            }
            d(O0, null, M0, z);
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
            i += an.M(6.0f);
        }
        if (oo6.a0) {
            i3 = i;
            i2 = 0;
        } else {
            i2 = i;
            i3 = 0;
        }
        this.b.setPadding(i3, 0, i2, 0);
        if (z) {
            if (oo6.a0) {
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

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0351  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v4, types: [android.graphics.drawable.Drawable, boolean[], int[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void i(int i) {
        TLRPC.User user;
        TLRPC.Chat chat;
        TLRPC.FileLocation fileLocation;
        String str;
        ?? r10;
        vg0 vg0Var;
        je0 je0Var;
        boolean z;
        String str2;
        boolean z2;
        int i2;
        TLRPC.UserStatus userStatus;
        TextView textView;
        ImageView imageView;
        boolean z3;
        char c;
        String str3;
        boolean z4;
        TLRPC.FileLocation fileLocation2;
        this.b0 = 0L;
        this.c0 = false;
        Object obj = this.K;
        if (obj instanceof TLRPC.User) {
            user = (TLRPC.User) obj;
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            TLRPC.FileLocation fileLocation3 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            this.b0 = user.id;
            fileLocation = fileLocation3;
            chat = null;
        } else if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat2 = (TLRPC.Chat) obj;
            TLRPC.ChatPhoto chatPhoto = chat2.photo;
            TLRPC.FileLocation fileLocation4 = chatPhoto != null ? chatPhoto.photo_small : null;
            this.b0 = chat2.id;
            this.c0 = xg2.Y(chat2);
            fileLocation = fileLocation4;
            chat = chat2;
            user = null;
        } else {
            user = null;
            chat = null;
            fileLocation = null;
        }
        String str4 = "";
        if (i != 0) {
            int i3 = wp7.A5;
            boolean z5 = (i & 2) != 0 && ((fileLocation2 = this.S) == null ? fileLocation != null : !(fileLocation != null && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.local_id == fileLocation.local_id));
            if (user != null && !z5 && (i & 4) != 0) {
                TLRPC.UserStatus userStatus2 = user.status;
                if ((userStatus2 != null ? userStatus2.expires : 0) != this.R) {
                    z5 = true;
                }
            }
            if (z5 || this.L != null || this.Q == null || (i & 1) == 0) {
                str3 = null;
                z4 = z5;
            } else {
                if (user != null) {
                    str3 = an.G2(an.E2(nee.r(user)));
                } else {
                    str3 = an.G2(an.E2(chat == null ? "" : chat.title));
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
        vg0 vg0Var2 = this.a;
        j4b j4bVar = this.c;
        j4b j4bVar2 = this.b;
        je0 je0Var2 = this.I;
        if (z6) {
            ((FrameLayout.LayoutParams) j4bVar2.getLayoutParams()).topMargin = an.M(19.0f);
            String str5 = (String) this.K;
            str5.getClass();
            char c2 = 65535;
            switch (str5.hashCode()) {
                case -1716307998:
                    if (str5.equals("archived")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -1237460524:
                    if (str5.equals("groups")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case -1197490811:
                    if (str5.equals("non_contacts")) {
                        c = 2;
                        c2 = c;
                        break;
                    }
                    break;
                case -567451565:
                    if (str5.equals("contacts")) {
                        c = 3;
                        c2 = c;
                        break;
                    }
                    break;
                case -268161860:
                    if (str5.equals("new_chats")) {
                        c2 = 4;
                        break;
                    }
                    break;
                case 3029900:
                    if (str5.equals("bots")) {
                        c2 = 5;
                        break;
                    }
                    break;
                case 3496342:
                    if (str5.equals("read")) {
                        c2 = 6;
                        break;
                    }
                    break;
                case 104264043:
                    if (str5.equals("muted")) {
                        c2 = 7;
                        break;
                    }
                    break;
                case 151051367:
                    if (str5.equals("existing_chats")) {
                        c2 = '\b';
                        break;
                    }
                    break;
                case 1432626128:
                    if (str5.equals("channels")) {
                        c2 = '\t';
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    je0Var2.f(11);
                    break;
                case 1:
                    je0Var2.f(6);
                    break;
                case 2:
                    je0Var2.f(5);
                    break;
                case 3:
                    je0Var2.f(4);
                    break;
                case 4:
                    je0Var2.f(24);
                    break;
                case 5:
                    je0Var2.f(8);
                    break;
                case 6:
                    je0Var2.f(10);
                    break;
                case 7:
                    je0Var2.f(9);
                    break;
                case '\b':
                    je0Var2.f(23);
                    break;
                case '\t':
                    je0Var2.f(7);
                    break;
            }
            vg0Var2.p(null, "50_50", je0Var2);
            this.M = "";
            je0Var = je0Var2;
            vg0Var = vg0Var2;
            r10 = 0;
        } else {
            ((FrameLayout.LayoutParams) j4bVar2.getLayoutParams()).topMargin = an.M(10.0f);
            if (user == null) {
                r10 = 0;
                z = false;
                r10 = 0;
                if (chat != null) {
                    je0Var2.p(chat);
                } else {
                    CharSequence charSequence = this.L;
                    int i4 = this.N;
                    if (charSequence != null) {
                        long j = i4;
                        String charSequence2 = charSequence.toString();
                        vg0Var = vg0Var2;
                        je0Var = je0Var2;
                        je0Var.j(j, charSequence2, null, null);
                    } else {
                        vg0Var = vg0Var2;
                        long j2 = i4;
                        je0Var = je0Var2;
                        je0Var.j(j2, "#", null, null);
                    }
                }
            } else {
                if (this.O && nee.D(user)) {
                    j4bVar2.l(oo6.M0(2131745463, null), true);
                    j4bVar.l(null, false);
                    je0Var2.f(1);
                    vg0Var2.m(null, "50_50", je0Var2, user);
                    ((FrameLayout.LayoutParams) j4bVar2.getLayoutParams()).topMargin = an.M(19.0f);
                    return;
                }
                z = false;
                z = false;
                je0Var2.q(user);
                TLRPC.UserStatus userStatus3 = user.status;
                if (userStatus3 != null) {
                    this.R = userStatus3.expires;
                } else {
                    this.R = 0;
                }
            }
            je0Var = je0Var2;
            vg0Var = vg0Var2;
            r10 = z;
        }
        CharSequence charSequence3 = this.L;
        bqd bqdVar = this.H;
        if (charSequence3 != null) {
            this.Q = r10;
            String str6 = this.P;
            if (str6 != null) {
                charSequence3 = an.y1(charSequence3, str6, bqdVar);
            }
            if (charSequence3 != null) {
                try {
                    z3 = false;
                    try {
                        charSequence3 = o24.m(charSequence3, j4bVar2.getPaint().getFontMetricsInt(), false, r10, 0);
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                }
                j4bVar2.l(charSequence3, z3);
            }
            z3 = false;
            j4bVar2.l(charSequence3, z3);
        } else {
            if (user != null) {
                String r = str == null ? nee.r(user) : an.G2(an.E2(str));
                this.Q = r;
                str2 = r;
            } else if (chat != null) {
                if (str == null) {
                    str = chat.title;
                }
                String G2 = an.G2(an.E2(str));
                this.Q = G2;
                str2 = G2;
            } else {
                this.Q = "";
                str2 = str4;
            }
            String str7 = this.P;
            CharSequence charSequence4 = str2;
            if (str7 != null) {
                charSequence4 = an.y1(str2, str7, bqdVar);
            }
            if (charSequence4 != null) {
                try {
                    z2 = false;
                    try {
                        charSequence4 = o24.m(charSequence4, j4bVar2.getPaint().getFontMetricsInt(), false, r10, 0);
                    } catch (Exception unused3) {
                    }
                } catch (Exception unused4) {
                }
                j4bVar2.l(charSequence4, z2);
            }
            z2 = false;
            j4bVar2.l(charSequence4, z2);
        }
        long c3 = user != null ? cm3.c(user) : chat != null ? cm3.c(chat) : 0L;
        nn nnVar = this.w;
        if (c3 == 0) {
            nnVar.g(r10, false);
            j4bVar2.setLeftDrawable((Drawable) r10);
        } else {
            nnVar.j(c3, false);
            nnVar.k(Integer.valueOf(fqd.u0(fqd.t9, bqdVar)));
            j4bVar2.setLeftDrawable(nnVar);
        }
        int i5 = this.T;
        if (user != null) {
            wp7.w1(i5);
            if (wp7.J2(user) && !wp7.w1(i5).T3()) {
                if (cm3.f(user.emoji_status) != 0) {
                    long f = cm3.f(user.emoji_status);
                    nn nnVar2 = this.x;
                    nnVar2.j(f, false);
                    nnVar2.k(Integer.valueOf(fqd.u0(fqd.t9, bqdVar)));
                    j4bVar2.i(nnVar2);
                } else {
                    if (this.s == null) {
                        this.s = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                        vde vdeVar = new vde(an.M(14.0f), an.M(14.0f), this.s);
                        this.s = vdeVar;
                        hrd.x(this, vdeVar, fqd.t9, bqdVar, PorterDuff.Mode.MULTIPLY);
                    }
                    j4bVar2.i(this.s);
                }
                j4bVar2.setRightDrawableTopPadding(-an.M(0.5f));
                if (this.M == null) {
                    j4bVar.setTextColor(this.U);
                    CharSequence charSequence5 = this.M;
                    String str8 = this.P;
                    if (str8 != null) {
                        charSequence5 = an.y1(charSequence5, str8, bqdVar);
                    }
                    i2 = 0;
                    j4bVar.l(charSequence5, false);
                } else if (user == null) {
                    i2 = 0;
                } else if (user.bot) {
                    j4bVar.setTextColor(this.U);
                    if (user.bot_chat_history || ((textView = this.n) != null && textView.getVisibility() == 0)) {
                        i2 = 0;
                        j4bVar.l(oo6.M0(2131752889, r10), false);
                    } else {
                        i2 = 0;
                        j4bVar.l(oo6.M0(2131752890, r10), false);
                    }
                } else if (user.id == aee.h(i5).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || wp7.w1(i5).f0.containsKey(Long.valueOf(user.id)))) {
                    i2 = 0;
                    j4bVar.setTextColor(this.V);
                    j4bVar.l(oo6.M0(2131747391, r10), false);
                } else {
                    j4bVar.setTextColor(this.U);
                    i2 = 0;
                    j4bVar.l(oo6.d0(i5, user, r10, r10), false);
                }
                imageView = this.d;
                if (imageView.getVisibility() != 0) {
                    imageView.setVisibility(8);
                    imageView.setImageResource(i2);
                } else {
                    imageView.getVisibility();
                }
                this.S = fileLocation;
                if (user == null) {
                    vg0Var.g(user, je0Var);
                } else if (chat != null) {
                    vg0Var.g(chat, je0Var);
                } else {
                    vg0Var.setImageDrawable(je0Var);
                }
                vg0Var.setRoundRadius(!this.c0 ? an.M(12.777778f) : (chat == null || !chat.forum) ? an.M(24.0f) : an.M(14.0f));
                hrd.W(j4bVar2, fqd.A6, bqdVar);
            }
        }
        j4bVar2.i(r10);
        j4bVar2.setRightDrawableTopPadding(0);
        if (this.M == null) {
        }
        imageView = this.d;
        if (imageView.getVisibility() != 0) {
        }
        this.S = fileLocation;
        if (user == null) {
        }
        vg0Var.setRoundRadius(!this.c0 ? an.M(12.777778f) : (chat == null || !chat.forum) ? an.M(24.0f) : an.M(14.0f));
        hrd.W(j4bVar2, fqd.A6, bqdVar);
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
        q28.e().b(this, q28.r4);
        this.x.a();
        this.w.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q28.e().n(this, q28.r4);
        this.x.b();
        this.w.b();
        this.a0.g();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.W) {
            canvas.drawLine(oo6.a0 ? 0.0f : an.M(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (oo6.a0 ? an.M(68.0f) : 0), getMeasuredHeight() - 1, fqd.h0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        CheckBoxSquare checkBoxSquare = this.f;
        if (checkBoxSquare == null || checkBoxSquare.getVisibility() != 0) {
            vk2 vk2Var = this.e;
            if (vk2Var != null && vk2Var.getVisibility() == 0) {
                accessibilityNodeInfo.setCheckable(true);
                accessibilityNodeInfo.setChecked(vk2Var.a.q);
                accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            }
        } else {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(checkBoxSquare.h);
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        }
        StringBuilder sb = new StringBuilder();
        j4b j4bVar = this.b;
        if (j4bVar != null) {
            CharSequence text = j4bVar.getText();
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
        j4b j4bVar2 = this.c;
        if (j4bVar2 != null) {
            CharSequence text3 = j4bVar2.getText();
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(this.d0 ? 56.0f : 58.0f) + (this.W ? 1 : 0), TLObject.FLAG_30));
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
        j4b j4bVar = this.b;
        j4bVar.setTextSize(15);
        boolean z = oo6.a0;
        j4bVar.setLayoutParams(hyg.d(-1, 20.0f, (z ? 5 : 3) | 48, z ? 30.0f : i + 66, 10.0f, z ? i + 66 : 30.0f, 0.0f));
        j4b j4bVar2 = this.c;
        j4bVar2.setTextSize(13);
        boolean z2 = oo6.a0;
        j4bVar2.setLayoutParams(hyg.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 30.0f : i + 66, 32.0f, z2 ? i + 66 : 30.0f, 0.0f));
        int M = an.M(22.0f);
        ee0 ee0Var = this.a;
        ee0Var.setRoundRadius(M);
        boolean z3 = oo6.a0;
        ee0Var.setLayoutParams(hyg.d(44, 44.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 8, 6.0f, z3 ? i + 8 : 0.0f, 0.0f));
        vk2 vk2Var = this.e;
        if (vk2Var != null) {
            boolean z4 = oo6.a0;
            vk2Var.setLayoutParams(hyg.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : i + 37, 32.0f, z4 ? i + 37 : 0.0f, 0.0f));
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
            y4h.a(this.y);
            this.y.setImageResource(R.drawable.ic_close_white);
            ImageView imageView3 = this.y;
            int i = fqd.u6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            bqd bqdVar = this.H;
            hrd.s(imageView3, i, bqdVar, mode);
            ImageView imageView4 = this.y;
            int i2 = fqd.c6;
            hrd.R(imageView4, fqd.d0(fqd.u0(i2, bqdVar), 5, -1), null, hrd.M(i2), bqdVar);
            ImageView imageView5 = this.y;
            boolean z = oo6.a0;
            addView(imageView5, hyg.d(30, 30.0f, (z ? 3 : 5) | 16, z ? 14.0f : 0.0f, 0.0f, z ? 0.0f : 14.0f, 0.0f));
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

    @Override // ypd
    public final void updateColors() {
        try {
            int i = this.U;
            int i2 = this.V;
            bqd bqdVar = this.H;
            if (!this.e0) {
                this.U = fqd.u0(fqd.s6, bqdVar);
                this.V = fqd.u0(fqd.Rl, bqdVar);
            }
            j4b j4bVar = this.c;
            if (j4bVar != null) {
                int textColor = j4bVar.getTextColor();
                if (textColor == i2 && i2 != i) {
                    j4bVar.setTextColor(this.V);
                } else if (textColor == i) {
                    j4bVar.setTextColor(this.U);
                }
            }
            ee0 ee0Var = this.a;
            if (ee0Var != null) {
                ee0Var.invalidate();
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public xde(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
