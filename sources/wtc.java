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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class wtc extends FrameLayout implements r18, c6c {
    public final f6c H;
    public final ld0 I;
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
    public final gd0 a;
    public final ya2 a0;
    public final t3b b;
    public long b0;
    public final t3b c;
    public boolean c0;
    public final ImageView d;
    public boolean d0;
    public final ck2 e;
    public boolean e0;
    public final CheckBoxSquare f;
    public final ImageView h;
    public final TextView n;
    public final TextView r;
    public Drawable s;
    public final pm w;
    public final pm x;
    public ImageView y;

    public wtc(int i, int i2, f6c f6cVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        int i4;
        int i5;
        this.T = ztc.w0;
        this.a0 = new ya2(this);
        this.H = f6cVar;
        if (z2) {
            TextView textView = new TextView(context);
            this.r = textView;
            textView.setGravity(17);
            nk4.w(textView, j6c.Bi, f6cVar, 1, 14.0f);
            textView.setBackground(b6c.f(j6c.xi, 14.0f));
            textView.setText(on6.M0(2131754479, null));
            textView.setPadding(cm.M(17.0f), 0, cm.M(17.0f), 0);
            boolean z3 = on6.a0;
            addView(textView, zdf.d(-2, 28.0f, (z3 ? 3 : 5) | 48, z3 ? 14.0f : 0.0f, 15.0f, z3 ? 0.0f : 14.0f, 0.0f));
            i3 = (int) Math.ceil((textView.getPaint().measureText(textView.getText().toString()) + cm.M(48.0f)) / cm.p);
        } else {
            i3 = 0;
        }
        this.U = j6c.u0(j6c.s6, f6cVar);
        this.V = j6c.u0(j6c.Rl, f6cVar);
        this.I = new ld0((f6c) null);
        gd0 gd0Var = new gd0((byte) 10, context, this);
        this.a = gd0Var;
        gd0Var.setRoundRadius(cm.M(24.0f));
        boolean z4 = on6.a0;
        addView(gd0Var, zdf.d(46, 46.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : i + 7, 6.0f, z4 ? i + 7 : 0.0f, 0.0f));
        setClipChildren(false);
        t3b t3bVar = new t3b(context);
        this.b = t3bVar;
        m7c.W(t3bVar, j6c.A6, f6cVar);
        t3bVar.setTypeface(cm.o());
        t3bVar.setTextSize(16);
        t3bVar.setGravity((on6.a0 ? 5 : 3) | 48);
        boolean z5 = on6.a0;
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
        addView(t3bVar, zdf.d(-1, 20.0f, i6, f, 10.0f, i5, 0.0f));
        this.w = new pm(cm.M(20.0f), t3bVar);
        this.x = new pm(cm.M(20.0f), t3bVar);
        t3b t3bVar2 = new t3b(context);
        this.c = t3bVar2;
        t3bVar2.setTextSize(15);
        t3bVar2.setGravity((on6.a0 ? 5 : 3) | 48);
        boolean z6 = on6.a0;
        addView(t3bVar2, zdf.d(-1, 20.0f, (z6 ? 5 : 3) | 48, z6 ? i3 + 28 : i + 64, 32.0f, z6 ? i + 64 : i3 + 28, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i7 = j6c.g6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        m7c.s(imageView, i7, f6cVar, mode);
        imageView.setVisibility(8);
        boolean z7 = on6.a0;
        addView(imageView, zdf.d(-2, -2.0f, (z7 ? 5 : 3) | 16, z7 ? 0.0f : 16.0f, 0.0f, z7 ? 16.0f : 0.0f, 0.0f));
        if (i2 == 2) {
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
            this.f = checkBoxSquare;
            boolean z8 = on6.a0;
            addView(checkBoxSquare, zdf.d(18, 18.0f, (z8 ? 3 : 5) | 16, z8 ? 19.0f : 0.0f, 0.0f, z8 ? 0.0f : 19.0f, 0.0f));
        } else if (i2 == 1) {
            ck2 ck2Var = new ck2(21, f6cVar, context);
            this.e = ck2Var;
            ck2Var.setDrawUnchecked(false);
            ck2Var.setDrawBackgroundAsArc(3);
            ck2Var.b(-1, j6c.X5, j6c.e7);
            boolean z9 = on6.a0;
            addView(ck2Var, zdf.d(24, 24.0f, (z9 ? 5 : 3) | 48, z9 ? 0.0f : i + 24, 36.0f, z9 ? i + 24 : 0.0f, 0.0f));
        } else if (i2 == 3) {
            ImageView imageView2 = new ImageView(context);
            this.h = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.account_check);
            m7c.s(imageView2, j6c.xi, f6cVar, mode);
            imageView2.setVisibility(8);
            boolean z10 = on6.a0;
            addView(imageView2, zdf.d(24, 24.0f, (z10 ? 3 : 5) | 16, z10 ? i + 10 : 0.0f, 0.0f, z10 ? 0.0f : i + 10, 0.0f));
        }
        if (z) {
            TextView textView2 = new TextView(context);
            this.n = textView2;
            nkf.b(textView2, 0.05f, 1.2f);
            textView2.setTextSize(1, 14.0f);
            m7c.X(textView2, j6c.di, f6cVar);
            textView2.setImportantForAccessibility(2);
            boolean z11 = on6.a0;
            addView(textView2, zdf.d(-2, -2.0f, (z11 ? 3 : 5) | 48, z11 ? 23.0f : 0.0f, 10.0f, z11 ? 0.0f : 23.0f, 0.0f));
        }
        setFocusable(true);
    }

    public final void a(String str, boolean z, boolean z2, boolean z3, View.OnClickListener onClickListener) {
        TextView textView = this.n;
        if (textView == null) {
            return;
        }
        int i = z2 ? j6c.mi : z ? j6c.li : (z3 && TextUtils.isEmpty(str)) ? j6c.xi : j6c.Wd;
        f6c f6cVar = this.H;
        int u0 = j6c.u0(i, f6cVar);
        m7c.X(textView, i, f6cVar);
        if (z || z2) {
            textView.setText(str);
            textView.setPadding(cm.M(6.0f), cm.M(0.66f), cm.M(6.0f), cm.M(1.0f));
            textView.setTranslationX(cm.M(6.0f));
            ShapeDrawable Y = j6c.Y(cm.M(32.0f), j6c.p1(0.12f, u0));
            i7c K = m7c.K(0.12f, i);
            textView.setBackground(Y);
            m7c.j(textView, Y, K, null, f6cVar);
            textView.setOnClickListener(onClickListener);
        } else if (z3 && TextUtils.isEmpty(str)) {
            textView.setText(on6.M0(2131754375, null));
            textView.setPadding(cm.M(6.0f), cm.M(0.66f), cm.M(6.0f), cm.M(1.0f));
            textView.setTranslationX(cm.M(6.0f));
            w2a V = j6c.V(j6c.p1(0.12f, u0), cm.M(32.0f), cm.M(32.0f));
            i7c K2 = m7c.K(0.12f, i);
            textView.setBackground(V);
            m7c.j(textView, V, null, K2, f6cVar);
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

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.s6));
        hashSet.add(Integer.valueOf(j6c.Rl));
        hashSet.add(Integer.valueOf(j6c.X5));
        hashSet.add(Integer.valueOf(j6c.e7));
        hashSet.add(Integer.valueOf(j6c.mi));
        hashSet.add(Integer.valueOf(j6c.li));
        hashSet.add(Integer.valueOf(j6c.Wd));
    }

    public final void b(int i, int i2) {
        int i3;
        float f;
        gd0 gd0Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gd0Var.getLayoutParams();
        layoutParams.leftMargin = cm.M(on6.a0 ? 0.0f : i + 7);
        layoutParams.rightMargin = cm.M(on6.a0 ? i + 7 : 0.0f);
        gd0Var.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        boolean z = on6.a0;
        CheckBoxSquare checkBoxSquare = this.f;
        if (z) {
            i3 = (checkBoxSquare != null ? 18 : 0) + 28;
        } else {
            i3 = i + 64 + i2;
        }
        layoutParams2.leftMargin = cm.M(i3);
        if (on6.a0) {
            f = i + 64 + i2;
        } else {
            f = (checkBoxSquare != null ? 18 : 0) + 28;
        }
        layoutParams2.rightMargin = cm.M(f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams3.leftMargin = cm.M(on6.a0 ? 28.0f : i + 64 + i2);
        layoutParams3.rightMargin = cm.M(on6.a0 ? i + 64 + i2 : 28.0f);
        ck2 ck2Var = this.e;
        if (ck2Var != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ck2Var.getLayoutParams();
            layoutParams4.leftMargin = cm.M(on6.a0 ? 0.0f : i + 32 + i2);
            layoutParams4.rightMargin = cm.M(on6.a0 ? i + 32 + i2 : 0.0f);
        }
    }

    public final void c(boolean z, boolean z2) {
        ck2 ck2Var = this.e;
        if (ck2Var != null) {
            if (ck2Var.getVisibility() != 0) {
                ck2Var.setVisibility(0);
            }
            ck2Var.a(z, z2);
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
        t3b t3bVar = this.b;
        if (obj == null && charSequence == null && charSequence2 == null) {
            this.M = null;
            this.L = null;
            this.J = false;
            this.K = null;
            t3bVar.l("", false);
            this.c.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.M = charSequence2;
        if (charSequence != null && t3bVar != null) {
            try {
                charSequence = m14.m(charSequence, t3bVar.getPaint().getFontMetricsInt(), false, null, 0);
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

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.n4) {
            this.b.invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.c0 && view == this.a) {
            rw3.a(canvas, j6c.P0, (view.getWidth() / 2.0f) + view.getX(), (view.getHeight() / 2.0f) + view.getY(), view.getHeight());
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(TLRPC.User user, boolean z) {
        d(user, null, null, z);
    }

    public final void f(g48 g48Var, CharSequence charSequence, boolean z) {
        String M0;
        Object X1;
        boolean z2 = g48Var.e;
        int i = this.T;
        if (z2) {
            M0 = g48Var.c <= 0 ? g48Var.f ? on6.M0(2131747646, null) : on6.M0(2131747647, null) : on6.M0(2131747651, null);
        } else {
            boolean z3 = g48Var.b;
            int i2 = g48Var.c;
            int i3 = g48Var.a;
            int i4 = 2131747462;
            if (i2 != 3 || i3 == Integer.MAX_VALUE) {
                if (i2 != 0 && i2 != 1) {
                    i4 = 2131747507;
                } else if (z3) {
                    M0 = on6.M0(2131747524, null);
                }
                M0 = on6.M0(i4, null);
            } else {
                int currentTime = i3 - ConnectionsManager.getInstance(i).getCurrentTime();
                M0 = currentTime <= 0 ? z3 ? on6.M0(2131747524, null) : on6.M0(2131747462, null) : currentTime < 3600 ? on6.a0("WillUnmuteIn", null, 2131742284, on6.G(currentTime / 60, "Minutes", new Object[0])) : currentTime < 86400 ? on6.a0("WillUnmuteIn", null, 2131742284, on6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0])) : currentTime < 31536000 ? on6.a0("WillUnmuteIn", null, 2131742284, on6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])) : null;
            }
            if (M0 == null) {
                M0 = on6.M0(2131747500, null);
            }
            if (g48Var.f) {
                M0 = M0.concat(", Auto");
            }
        }
        if (gl3.B(g48Var.d)) {
            TLRPC.EncryptedChat a1 = ep7.s1(i).a1(Integer.valueOf((int) (g48Var.d & 4294967295L)));
            if (a1 == null || (X1 = ep7.s1(i).X1(Long.valueOf(a1.user_id))) == null) {
                return;
            }
            d(X1, charSequence, M0, false);
            return;
        }
        if (gl3.D(g48Var.d)) {
            Object X12 = ep7.s1(i).X1(Long.valueOf(g48Var.d));
            if (X12 != null) {
                d(X12, charSequence, M0, z);
                return;
            }
            return;
        }
        Object M02 = ep7.s1(i).M0(Long.valueOf(-g48Var.d));
        if (M02 != null) {
            d(M02, charSequence, M0, z);
        }
    }

    public final void g(int i, zqc zqcVar, boolean z) {
        CharSequence M0;
        long j = zqcVar.y;
        if (j > 0) {
            TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(j));
            String p = muc.p(X1);
            if (X1 != null) {
                d(X1, null, !TextUtils.isEmpty(p) ? y40.i("@", p) : X1.bot ? on6.M0(2131753143, null) : X1.contact ? on6.M0(2131750751, null) : on6.M0(2131750678, null), z);
                return;
            }
            return;
        }
        TLRPC.Chat M02 = ep7.s1(i).M0(Long.valueOf(-j));
        if (M02 != null) {
            if (M02.participants_count != 0) {
                boolean V = dg2.V(M02);
                int i2 = M02.participants_count;
                M0 = V ? on6.H(',', "Subscribers", i2) : on6.H(',', "Members", i2);
            } else {
                M0 = !dg2.t0(M02) ? (!dg2.T(M02) || M02.megagroup) ? on6.M0(2131748323, null) : on6.M0(2131752293, null) : (!dg2.T(M02) || M02.megagroup) ? on6.M0(2131748320, null) : on6.M0(2131752282, null);
            }
            d(M02, null, M0, z);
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
            i += cm.M(6.0f);
        }
        if (on6.a0) {
            i3 = i;
            i2 = 0;
        } else {
            i2 = i;
            i3 = 0;
        }
        this.b.setPadding(i3, 0, i2, 0);
        if (z) {
            if (on6.a0) {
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
        xf0 xf0Var;
        ld0 ld0Var;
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
            this.c0 = dg2.Y(chat2);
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
            int i3 = ep7.z5;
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
                    str3 = cm.F2(cm.D2(muc.r(user)));
                } else {
                    str3 = cm.F2(cm.D2(chat == null ? "" : chat.title));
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
        xf0 xf0Var2 = this.a;
        t3b t3bVar = this.c;
        t3b t3bVar2 = this.b;
        ld0 ld0Var2 = this.I;
        if (z6) {
            ((FrameLayout.LayoutParams) t3bVar2.getLayoutParams()).topMargin = cm.M(19.0f);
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
                    ld0Var2.f(11);
                    break;
                case 1:
                    ld0Var2.f(6);
                    break;
                case 2:
                    ld0Var2.f(5);
                    break;
                case 3:
                    ld0Var2.f(4);
                    break;
                case 4:
                    ld0Var2.f(24);
                    break;
                case 5:
                    ld0Var2.f(8);
                    break;
                case 6:
                    ld0Var2.f(10);
                    break;
                case 7:
                    ld0Var2.f(9);
                    break;
                case '\b':
                    ld0Var2.f(23);
                    break;
                case '\t':
                    ld0Var2.f(7);
                    break;
            }
            xf0Var2.p(null, "50_50", ld0Var2);
            this.M = "";
            ld0Var = ld0Var2;
            xf0Var = xf0Var2;
            r10 = 0;
        } else {
            ((FrameLayout.LayoutParams) t3bVar2.getLayoutParams()).topMargin = cm.M(10.0f);
            if (user == null) {
                r10 = 0;
                z = false;
                r10 = 0;
                if (chat != null) {
                    ld0Var2.p(chat);
                } else {
                    CharSequence charSequence = this.L;
                    int i4 = this.N;
                    if (charSequence != null) {
                        long j = i4;
                        String charSequence2 = charSequence.toString();
                        xf0Var = xf0Var2;
                        ld0Var = ld0Var2;
                        ld0Var.j(j, charSequence2, null, null);
                    } else {
                        xf0Var = xf0Var2;
                        long j2 = i4;
                        ld0Var = ld0Var2;
                        ld0Var.j(j2, "#", null, null);
                    }
                }
            } else {
                if (this.O && muc.D(user)) {
                    t3bVar2.l(on6.M0(2131745505, null), true);
                    t3bVar.l(null, false);
                    ld0Var2.f(1);
                    xf0Var2.m(null, "50_50", ld0Var2, user);
                    ((FrameLayout.LayoutParams) t3bVar2.getLayoutParams()).topMargin = cm.M(19.0f);
                    return;
                }
                z = false;
                z = false;
                ld0Var2.q(user);
                TLRPC.UserStatus userStatus3 = user.status;
                if (userStatus3 != null) {
                    this.R = userStatus3.expires;
                } else {
                    this.R = 0;
                }
            }
            ld0Var = ld0Var2;
            xf0Var = xf0Var2;
            r10 = z;
        }
        CharSequence charSequence3 = this.L;
        f6c f6cVar = this.H;
        if (charSequence3 != null) {
            this.Q = r10;
            String str6 = this.P;
            if (str6 != null) {
                charSequence3 = cm.x1(charSequence3, str6, f6cVar);
            }
            if (charSequence3 != null) {
                try {
                    z3 = false;
                    try {
                        charSequence3 = m14.m(charSequence3, t3bVar2.getPaint().getFontMetricsInt(), false, r10, 0);
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                }
                t3bVar2.l(charSequence3, z3);
            }
            z3 = false;
            t3bVar2.l(charSequence3, z3);
        } else {
            if (user != null) {
                String r = str == null ? muc.r(user) : cm.F2(cm.D2(str));
                this.Q = r;
                str2 = r;
            } else if (chat != null) {
                if (str == null) {
                    str = chat.title;
                }
                String F2 = cm.F2(cm.D2(str));
                this.Q = F2;
                str2 = F2;
            } else {
                this.Q = "";
                str2 = str4;
            }
            String str7 = this.P;
            CharSequence charSequence4 = str2;
            if (str7 != null) {
                charSequence4 = cm.x1(str2, str7, f6cVar);
            }
            if (charSequence4 != null) {
                try {
                    z2 = false;
                    try {
                        charSequence4 = m14.m(charSequence4, t3bVar2.getPaint().getFontMetricsInt(), false, r10, 0);
                    } catch (Exception unused3) {
                    }
                } catch (Exception unused4) {
                }
                t3bVar2.l(charSequence4, z2);
            }
            z2 = false;
            t3bVar2.l(charSequence4, z2);
        }
        long c3 = user != null ? gl3.c(user) : chat != null ? gl3.c(chat) : 0L;
        pm pmVar = this.w;
        if (c3 == 0) {
            pmVar.g(r10, false);
            t3bVar2.setLeftDrawable((Drawable) r10);
        } else {
            pmVar.j(c3, false);
            pmVar.k(Integer.valueOf(j6c.u0(j6c.t9, f6cVar)));
            t3bVar2.setLeftDrawable(pmVar);
        }
        int i5 = this.T;
        if (user != null) {
            ep7.s1(i5);
            if (ep7.F2(user) && !ep7.s1(i5).N3()) {
                if (gl3.f(user.emoji_status) != 0) {
                    long f = gl3.f(user.emoji_status);
                    pm pmVar2 = this.x;
                    pmVar2.j(f, false);
                    pmVar2.k(Integer.valueOf(j6c.u0(j6c.t9, f6cVar)));
                    t3bVar2.i(pmVar2);
                } else {
                    if (this.s == null) {
                        this.s = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                        utc utcVar = new utc(cm.M(14.0f), cm.M(14.0f), this.s);
                        this.s = utcVar;
                        m7c.x(this, utcVar, j6c.t9, f6cVar, PorterDuff.Mode.MULTIPLY);
                    }
                    t3bVar2.i(this.s);
                }
                t3bVar2.setRightDrawableTopPadding(-cm.M(0.5f));
                if (this.M == null) {
                    t3bVar.setTextColor(this.U);
                    CharSequence charSequence5 = this.M;
                    String str8 = this.P;
                    if (str8 != null) {
                        charSequence5 = cm.x1(charSequence5, str8, f6cVar);
                    }
                    i2 = 0;
                    t3bVar.l(charSequence5, false);
                } else if (user == null) {
                    i2 = 0;
                } else if (user.bot) {
                    t3bVar.setTextColor(this.U);
                    if (user.bot_chat_history || ((textView = this.n) != null && textView.getVisibility() == 0)) {
                        i2 = 0;
                        t3bVar.l(on6.M0(2131752921, r10), false);
                    } else {
                        i2 = 0;
                        t3bVar.l(on6.M0(2131752922, r10), false);
                    }
                } else if (user.id == ztc.h(i5).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || ep7.s1(i5).f0.containsKey(Long.valueOf(user.id)))) {
                    i2 = 0;
                    t3bVar.setTextColor(this.V);
                    t3bVar.l(on6.M0(2131747432, r10), false);
                } else {
                    t3bVar.setTextColor(this.U);
                    i2 = 0;
                    t3bVar.l(on6.d0(i5, user, r10, r10), false);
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
                    xf0Var.g(user, ld0Var);
                } else if (chat != null) {
                    xf0Var.g(chat, ld0Var);
                } else {
                    xf0Var.setImageDrawable(ld0Var);
                }
                xf0Var.setRoundRadius(!this.c0 ? cm.M(12.777778f) : (chat == null || !chat.forum) ? cm.M(24.0f) : cm.M(14.0f));
                m7c.W(t3bVar2, j6c.A6, f6cVar);
            }
        }
        t3bVar2.i(r10);
        t3bVar2.setRightDrawableTopPadding(0);
        if (this.M == null) {
        }
        imageView = this.d;
        if (imageView.getVisibility() != 0) {
        }
        this.S = fileLocation;
        if (user == null) {
        }
        xf0Var.setRoundRadius(!this.c0 ? cm.M(12.777778f) : (chat == null || !chat.forum) ? cm.M(24.0f) : cm.M(14.0f));
        m7c.W(t3bVar2, j6c.A6, f6cVar);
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
        v18.e().b(this, v18.n4);
        this.x.a();
        this.w.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.e().n(this, v18.n4);
        this.x.b();
        this.w.b();
        this.a0.g();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.W) {
            canvas.drawLine(on6.a0 ? 0.0f : cm.M(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (on6.a0 ? cm.M(68.0f) : 0), getMeasuredHeight() - 1, j6c.h0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        CheckBoxSquare checkBoxSquare = this.f;
        if (checkBoxSquare == null || checkBoxSquare.getVisibility() != 0) {
            ck2 ck2Var = this.e;
            if (ck2Var != null && ck2Var.getVisibility() == 0) {
                accessibilityNodeInfo.setCheckable(true);
                accessibilityNodeInfo.setChecked(ck2Var.a.q);
                accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            }
        } else {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(checkBoxSquare.h);
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        }
        StringBuilder sb = new StringBuilder();
        t3b t3bVar = this.b;
        if (t3bVar != null) {
            CharSequence text = t3bVar.getText();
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
        t3b t3bVar2 = this.c;
        if (t3bVar2 != null) {
            CharSequence text3 = t3bVar2.getText();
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(this.d0 ? 56.0f : 58.0f) + (this.W ? 1 : 0), TLObject.FLAG_30));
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
        t3b t3bVar = this.b;
        t3bVar.setTextSize(15);
        boolean z = on6.a0;
        t3bVar.setLayoutParams(zdf.d(-1, 20.0f, (z ? 5 : 3) | 48, z ? 30.0f : i + 66, 10.0f, z ? i + 66 : 30.0f, 0.0f));
        t3b t3bVar2 = this.c;
        t3bVar2.setTextSize(13);
        boolean z2 = on6.a0;
        t3bVar2.setLayoutParams(zdf.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 30.0f : i + 66, 32.0f, z2 ? i + 66 : 30.0f, 0.0f));
        int M = cm.M(22.0f);
        gd0 gd0Var = this.a;
        gd0Var.setRoundRadius(M);
        boolean z3 = on6.a0;
        gd0Var.setLayoutParams(zdf.d(44, 44.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 8, 6.0f, z3 ? i + 8 : 0.0f, 0.0f));
        ck2 ck2Var = this.e;
        if (ck2Var != null) {
            boolean z4 = on6.a0;
            ck2Var.setLayoutParams(zdf.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : i + 37, 32.0f, z4 ? i + 37 : 0.0f, 0.0f));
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
            nkf.a(this.y);
            this.y.setImageResource(R.drawable.ic_close_white);
            ImageView imageView3 = this.y;
            int i = j6c.u6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            f6c f6cVar = this.H;
            m7c.s(imageView3, i, f6cVar, mode);
            ImageView imageView4 = this.y;
            int i2 = j6c.c6;
            m7c.R(imageView4, j6c.c0(j6c.u0(i2, f6cVar), 5, -1), null, m7c.M(i2), f6cVar);
            ImageView imageView5 = this.y;
            boolean z = on6.a0;
            addView(imageView5, zdf.d(30, 30.0f, (z ? 3 : 5) | 16, z ? 14.0f : 0.0f, 0.0f, z ? 0.0f : 14.0f, 0.0f));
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

    @Override // c6c
    public final void updateColors() {
        try {
            int i = this.U;
            int i2 = this.V;
            f6c f6cVar = this.H;
            if (!this.e0) {
                this.U = j6c.u0(j6c.s6, f6cVar);
                this.V = j6c.u0(j6c.Rl, f6cVar);
            }
            t3b t3bVar = this.c;
            if (t3bVar != null) {
                int textColor = t3bVar.getTextColor();
                if (textColor == i2 && i2 != i) {
                    t3bVar.setTextColor(this.V);
                } else if (textColor == i) {
                    t3bVar.setTextColor(this.U);
                }
            }
            gd0 gd0Var = this.a;
            if (gd0Var != null) {
                gd0Var.invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public wtc(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
