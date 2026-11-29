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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class xdc extends FrameLayout implements kp7, tqb {
    public final wqb E;
    public final rc0 F;
    public boolean G;
    public Object H;
    public CharSequence I;
    public CharSequence J;
    public int K;
    public boolean L;
    public String M;
    public String N;
    public int O;
    public TLRPC.FileLocation P;
    public final int Q;
    public int R;
    public int S;
    public boolean T;
    public final d92 U;
    public long V;
    public boolean W;
    public final mc0 a;
    public boolean a0;
    public final yoa b;
    public boolean b0;
    public final yoa c;
    public final ImageView d;
    public final vh2 e;
    public final CheckBoxSquare f;
    public final ImageView h;
    public final TextView n;
    public final TextView r;
    public Drawable s;
    public final um w;
    public final um x;
    public ImageView y;

    public xdc(int i, int i2, wqb wqbVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        int i4;
        int i5;
        this.Q = aec.t0;
        this.U = new d92(this);
        this.E = wqbVar;
        if (z2) {
            TextView textView = new TextView(context);
            this.r = textView;
            textView.setGravity(17);
            te4.w(textView, brb.Ji, wqbVar, 1, 14.0f);
            textView.setBackground(sqb.f(brb.Fi, 14.0f));
            textView.setText(nd6.M0(2131754479, null));
            textView.setPadding(hm.L(17.0f), 0, hm.L(17.0f), 0);
            boolean z3 = nd6.a0;
            addView(textView, dve.d(-2, 28.0f, (z3 ? 3 : 5) | 48, z3 ? 14.0f : 0.0f, 15.0f, z3 ? 0.0f : 14.0f, 0.0f));
            i3 = (int) Math.ceil((textView.getPaint().measureText(textView.getText().toString()) + hm.L(48.0f)) / hm.p);
        } else {
            i3 = 0;
        }
        this.R = brb.v0(brb.y6, wqbVar);
        this.S = brb.v0(brb.Zl, wqbVar);
        this.F = new rc0((wqb) null);
        mc0 mc0Var = new mc0((byte) 10, context, this);
        this.a = mc0Var;
        mc0Var.setRoundRadius(hm.L(24.0f));
        boolean z4 = nd6.a0;
        addView(mc0Var, dve.d(46, 46.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : i + 7, 6.0f, z4 ? i + 7 : 0.0f, 0.0f));
        setClipChildren(false);
        yoa yoaVar = new yoa(context);
        this.b = yoaVar;
        asb.W(yoaVar, brb.G6, wqbVar);
        yoaVar.setTypeface(hm.o());
        yoaVar.setTextSize(16);
        yoaVar.setGravity((nd6.a0 ? 5 : 3) | 48);
        boolean z5 = nd6.a0;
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
        addView(yoaVar, dve.d(-1, 20.0f, i6, f, 10.0f, i5, 0.0f));
        this.w = new um(hm.L(20.0f), yoaVar);
        this.x = new um(hm.L(20.0f), yoaVar);
        yoa yoaVar2 = new yoa(context);
        this.c = yoaVar2;
        yoaVar2.setTextSize(15);
        yoaVar2.setGravity((nd6.a0 ? 5 : 3) | 48);
        boolean z6 = nd6.a0;
        addView(yoaVar2, dve.d(-1, 20.0f, (z6 ? 5 : 3) | 48, z6 ? i3 + 28 : i + 64, 32.0f, z6 ? i + 64 : i3 + 28, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i7 = brb.m6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        asb.s(imageView, i7, wqbVar, mode);
        imageView.setVisibility(8);
        boolean z7 = nd6.a0;
        addView(imageView, dve.d(-2, -2.0f, (z7 ? 5 : 3) | 16, z7 ? 0.0f : 16.0f, 0.0f, z7 ? 16.0f : 0.0f, 0.0f));
        if (i2 == 2) {
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
            this.f = checkBoxSquare;
            boolean z8 = nd6.a0;
            addView(checkBoxSquare, dve.d(18, 18.0f, (z8 ? 3 : 5) | 16, z8 ? 19.0f : 0.0f, 0.0f, z8 ? 0.0f : 19.0f, 0.0f));
        } else if (i2 == 1) {
            vh2 vh2Var = new vh2(21, wqbVar, context);
            this.e = vh2Var;
            vh2Var.setDrawUnchecked(false);
            vh2Var.setDrawBackgroundAsArc(3);
            vh2Var.b(-1, brb.d6, brb.k7);
            boolean z9 = nd6.a0;
            addView(vh2Var, dve.d(24, 24.0f, (z9 ? 5 : 3) | 48, z9 ? 0.0f : i + 24, 36.0f, z9 ? i + 24 : 0.0f, 0.0f));
        } else if (i2 == 3) {
            ImageView imageView2 = new ImageView(context);
            this.h = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.account_check);
            asb.s(imageView2, brb.Fi, wqbVar, mode);
            imageView2.setVisibility(8);
            boolean z10 = nd6.a0;
            addView(imageView2, dve.d(24, 24.0f, (z10 ? 3 : 5) | 16, z10 ? i + 10 : 0.0f, 0.0f, z10 ? 0.0f : i + 10, 0.0f));
        }
        if (z) {
            TextView textView2 = new TextView(context);
            this.n = textView2;
            s1f.b(textView2, 0.05f, 1.2f);
            textView2.setTextSize(1, 14.0f);
            asb.X(textView2, brb.li, wqbVar);
            textView2.setImportantForAccessibility(2);
            boolean z11 = nd6.a0;
            addView(textView2, dve.d(-2, -2.0f, (z11 ? 3 : 5) | 48, z11 ? 23.0f : 0.0f, 10.0f, z11 ? 0.0f : 23.0f, 0.0f));
        }
        setFocusable(true);
    }

    public final void a(String str, boolean z, boolean z2, boolean z3, View.OnClickListener onClickListener) {
        TextView textView = this.n;
        if (textView == null) {
            return;
        }
        int i = z2 ? brb.ui : z ? brb.ti : (z3 && TextUtils.isEmpty(str)) ? brb.Fi : brb.ce;
        wqb wqbVar = this.E;
        int v0 = brb.v0(i, wqbVar);
        asb.X(textView, i, wqbVar);
        if (z || z2) {
            textView.setText(str);
            textView.setPadding(hm.L(6.0f), hm.L(0.66f), hm.L(6.0f), hm.L(1.0f));
            textView.setTranslationX(hm.L(6.0f));
            ShapeDrawable b0 = brb.b0(hm.L(32.0f), brb.p1(0.12f, v0));
            wrb K = asb.K(0.12f, i);
            textView.setBackground(b0);
            asb.j(textView, b0, K, null, wqbVar);
            textView.setOnClickListener(onClickListener);
        } else if (z3 && TextUtils.isEmpty(str)) {
            textView.setText(nd6.M0(2131754375, null));
            textView.setPadding(hm.L(6.0f), hm.L(0.66f), hm.L(6.0f), hm.L(1.0f));
            textView.setTranslationX(hm.L(6.0f));
            hg0 Y = brb.Y(brb.p1(0.12f, v0), hm.L(32.0f), hm.L(32.0f));
            wrb K2 = asb.K(0.12f, i);
            textView.setBackground(Y);
            asb.j(textView, Y, null, K2, wqbVar);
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

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.y6));
        hashSet.add(Integer.valueOf(brb.Zl));
        hashSet.add(Integer.valueOf(brb.d6));
        hashSet.add(Integer.valueOf(brb.k7));
        hashSet.add(Integer.valueOf(brb.ui));
        hashSet.add(Integer.valueOf(brb.ti));
        hashSet.add(Integer.valueOf(brb.ce));
    }

    public final void b(int i, int i2) {
        int i3;
        float f;
        mc0 mc0Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) mc0Var.getLayoutParams();
        layoutParams.leftMargin = hm.L(nd6.a0 ? 0.0f : i + 7);
        layoutParams.rightMargin = hm.L(nd6.a0 ? i + 7 : 0.0f);
        mc0Var.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        boolean z = nd6.a0;
        CheckBoxSquare checkBoxSquare = this.f;
        if (z) {
            i3 = (checkBoxSquare != null ? 18 : 0) + 28;
        } else {
            i3 = i + 64 + i2;
        }
        layoutParams2.leftMargin = hm.L(i3);
        if (nd6.a0) {
            f = i + 64 + i2;
        } else {
            f = (checkBoxSquare != null ? 18 : 0) + 28;
        }
        layoutParams2.rightMargin = hm.L(f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams3.leftMargin = hm.L(nd6.a0 ? 28.0f : i + 64 + i2);
        layoutParams3.rightMargin = hm.L(nd6.a0 ? i + 64 + i2 : 28.0f);
        vh2 vh2Var = this.e;
        if (vh2Var != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) vh2Var.getLayoutParams();
            layoutParams4.leftMargin = hm.L(nd6.a0 ? 0.0f : i + 32 + i2);
            layoutParams4.rightMargin = hm.L(nd6.a0 ? i + 32 + i2 : 0.0f);
        }
    }

    public final void c(boolean z, boolean z2) {
        vh2 vh2Var = this.e;
        if (vh2Var != null) {
            if (vh2Var.getVisibility() != 0) {
                vh2Var.setVisibility(0);
            }
            vh2Var.a(z, z2);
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
        yoa yoaVar = this.b;
        if (obj == null && charSequence == null && charSequence2 == null) {
            this.J = null;
            this.I = null;
            this.G = false;
            this.H = null;
            yoaVar.l("", false);
            this.c.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.J = charSequence2;
        if (charSequence != null && yoaVar != null) {
            try {
                charSequence = uw3.m(charSequence, yoaVar.getPaint().getFontMetricsInt(), false, null, 0);
            } catch (Exception unused) {
            }
        }
        this.I = charSequence;
        this.G = !(obj instanceof String);
        this.H = obj;
        this.T = z;
        setWillNotDraw(!z);
        i(0);
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.l4) {
            this.b.invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.W && view == this.a) {
            is3.a(canvas, brb.R0, (view.getWidth() / 2.0f) + view.getX(), (view.getHeight() / 2.0f) + view.getY(), view.getHeight());
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(TLRPC.User user, boolean z) {
        d(user, null, null, z);
    }

    public final void f(bs7 bs7Var, CharSequence charSequence, boolean z) {
        String M0;
        Object Y1;
        boolean z2 = bs7Var.e;
        int i = this.Q;
        if (z2) {
            M0 = bs7Var.c <= 0 ? bs7Var.f ? nd6.M0(2131747735, null) : nd6.M0(2131747736, null) : nd6.M0(2131747740, null);
        } else {
            boolean z3 = bs7Var.b;
            int i2 = bs7Var.c;
            int i3 = bs7Var.a;
            int i4 = 2131747551;
            if (i2 != 3 || i3 == Integer.MAX_VALUE) {
                if (i2 != 0 && i2 != 1) {
                    i4 = 2131747596;
                } else if (z3) {
                    M0 = nd6.M0(2131747613, null);
                }
                M0 = nd6.M0(i4, null);
            } else {
                int currentTime = i3 - ConnectionsManager.getInstance(i).getCurrentTime();
                M0 = currentTime <= 0 ? z3 ? nd6.M0(2131747613, null) : nd6.M0(2131747551, null) : currentTime < 3600 ? nd6.a0("WillUnmuteIn", null, 2131742464, nd6.G(currentTime / 60, "Minutes", new Object[0])) : currentTime < 86400 ? nd6.a0("WillUnmuteIn", null, 2131742464, nd6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0])) : currentTime < 31536000 ? nd6.a0("WillUnmuteIn", null, 2131742464, nd6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])) : null;
            }
            if (M0 == null) {
                M0 = nd6.M0(2131747589, null);
            }
            if (bs7Var.f) {
                M0 = M0.concat(", Auto");
            }
        }
        if (fh3.B(bs7Var.d)) {
            TLRPC.EncryptedChat b1 = ye7.t1(i).b1(Integer.valueOf((int) (bs7Var.d & 4294967295L)));
            if (b1 == null || (Y1 = ye7.t1(i).Y1(Long.valueOf(b1.user_id))) == null) {
                return;
            }
            d(Y1, charSequence, M0, false);
            return;
        }
        if (fh3.D(bs7Var.d)) {
            Object Y12 = ye7.t1(i).Y1(Long.valueOf(bs7Var.d));
            if (Y12 != null) {
                d(Y12, charSequence, M0, z);
                return;
            }
            return;
        }
        Object N0 = ye7.t1(i).N0(Long.valueOf(-bs7Var.d));
        if (N0 != null) {
            d(N0, charSequence, M0, z);
        }
    }

    public final void g(int i, ebc ebcVar, boolean z) {
        CharSequence M0;
        long j = ebcVar.y;
        if (j > 0) {
            TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(j));
            String p = nec.p(Y1);
            if (Y1 != null) {
                d(Y1, null, !TextUtils.isEmpty(p) ? b10.i("@", p) : Y1.bot ? nd6.M0(2131753117, null) : Y1.contact ? nd6.M0(2131750725, null) : nd6.M0(2131750652, null), z);
                return;
            }
            return;
        }
        TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-j));
        if (N0 != null) {
            if (N0.participants_count != 0) {
                boolean V = de2.V(N0);
                int i2 = N0.participants_count;
                M0 = V ? nd6.H(',', "Subscribers", i2) : nd6.H(',', "Members", i2);
            } else {
                M0 = !de2.t0(N0) ? (!de2.T(N0) || N0.megagroup) ? nd6.M0(2131748363, null) : nd6.M0(2131752267, null) : (!de2.T(N0) || N0.megagroup) ? nd6.M0(2131748360, null) : nd6.M0(2131752256, null);
            }
            d(N0, null, M0, z);
        }
    }

    public Object getCurrentObject() {
        return this.H;
    }

    public long getDialogId() {
        return this.V;
    }

    public CharSequence getName() {
        return this.b.getText();
    }

    public final void h(int i, boolean z) {
        int i2;
        int i3;
        int i4;
        if (i > 0) {
            i += hm.L(6.0f);
        }
        if (nd6.a0) {
            i3 = i;
            i2 = 0;
        } else {
            i2 = i;
            i3 = 0;
        }
        this.b.setPadding(i3, 0, i2, 0);
        if (z) {
            if (nd6.a0) {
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
    public final void i(int i) {
        TLRPC.User user;
        TLRPC.Chat chat;
        TLRPC.FileLocation fileLocation;
        String str;
        ?? r10;
        df0 df0Var;
        rc0 rc0Var;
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
        this.V = 0L;
        this.W = false;
        Object obj = this.H;
        if (obj instanceof TLRPC.User) {
            user = (TLRPC.User) obj;
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            TLRPC.FileLocation fileLocation3 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            this.V = user.id;
            fileLocation = fileLocation3;
            chat = null;
        } else if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat2 = (TLRPC.Chat) obj;
            TLRPC.ChatPhoto chatPhoto = chat2.photo;
            TLRPC.FileLocation fileLocation4 = chatPhoto != null ? chatPhoto.photo_small : null;
            this.V = chat2.id;
            this.W = de2.Y(chat2);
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
            int i3 = ye7.t5;
            boolean z5 = (i & 2) != 0 && ((fileLocation2 = this.P) == null ? fileLocation != null : !(fileLocation != null && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.local_id == fileLocation.local_id));
            if (user != null && !z5 && (i & 4) != 0) {
                TLRPC.UserStatus userStatus2 = user.status;
                if ((userStatus2 != null ? userStatus2.expires : 0) != this.O) {
                    z5 = true;
                }
            }
            if (z5 || this.I != null || this.N == null || (i & 1) == 0) {
                str3 = null;
                z4 = z5;
            } else {
                if (user != null) {
                    str3 = hm.C2(hm.A2(nec.r(user)));
                } else {
                    str3 = hm.C2(hm.A2(chat == null ? "" : chat.title));
                }
                z4 = z5;
                if (!str3.equals(this.N)) {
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
        boolean z6 = this.H instanceof String;
        df0 df0Var2 = this.a;
        yoa yoaVar = this.c;
        yoa yoaVar2 = this.b;
        rc0 rc0Var2 = this.F;
        if (z6) {
            ((FrameLayout.LayoutParams) yoaVar2.getLayoutParams()).topMargin = hm.L(19.0f);
            String str5 = (String) this.H;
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
                    rc0Var2.f(11);
                    break;
                case 1:
                    rc0Var2.f(6);
                    break;
                case 2:
                    rc0Var2.f(5);
                    break;
                case 3:
                    rc0Var2.f(4);
                    break;
                case 4:
                    rc0Var2.f(24);
                    break;
                case 5:
                    rc0Var2.f(8);
                    break;
                case 6:
                    rc0Var2.f(10);
                    break;
                case 7:
                    rc0Var2.f(9);
                    break;
                case '\b':
                    rc0Var2.f(23);
                    break;
                case '\t':
                    rc0Var2.f(7);
                    break;
            }
            df0Var2.p(null, "50_50", rc0Var2);
            this.J = "";
            rc0Var = rc0Var2;
            df0Var = df0Var2;
            r10 = 0;
        } else {
            ((FrameLayout.LayoutParams) yoaVar2.getLayoutParams()).topMargin = hm.L(10.0f);
            if (user == null) {
                r10 = 0;
                z = false;
                r10 = 0;
                if (chat != null) {
                    rc0Var2.p(chat);
                } else {
                    CharSequence charSequence = this.I;
                    int i4 = this.K;
                    if (charSequence != null) {
                        long j = i4;
                        String charSequence2 = charSequence.toString();
                        df0Var = df0Var2;
                        rc0Var = rc0Var2;
                        rc0Var.j(j, charSequence2, null, null);
                    } else {
                        df0Var = df0Var2;
                        long j2 = i4;
                        rc0Var = rc0Var2;
                        rc0Var.j(j2, "#", null, null);
                    }
                }
            } else {
                if (this.L && nec.D(user)) {
                    yoaVar2.l(nd6.M0(2131745597, null), true);
                    yoaVar.l(null, false);
                    rc0Var2.f(1);
                    df0Var2.n(null, "50_50", rc0Var2, user);
                    ((FrameLayout.LayoutParams) yoaVar2.getLayoutParams()).topMargin = hm.L(19.0f);
                    return;
                }
                z = false;
                z = false;
                rc0Var2.q(user);
                TLRPC.UserStatus userStatus3 = user.status;
                if (userStatus3 != null) {
                    this.O = userStatus3.expires;
                } else {
                    this.O = 0;
                }
            }
            rc0Var = rc0Var2;
            df0Var = df0Var2;
            r10 = z;
        }
        CharSequence charSequence3 = this.I;
        wqb wqbVar = this.E;
        if (charSequence3 != null) {
            this.N = r10;
            String str6 = this.M;
            if (str6 != null) {
                charSequence3 = hm.u1(charSequence3, str6, wqbVar);
            }
            if (charSequence3 != null) {
                try {
                    z3 = false;
                    try {
                        charSequence3 = uw3.m(charSequence3, yoaVar2.getPaint().getFontMetricsInt(), false, r10, 0);
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                }
                yoaVar2.l(charSequence3, z3);
            }
            z3 = false;
            yoaVar2.l(charSequence3, z3);
        } else {
            if (user != null) {
                String r = str == null ? nec.r(user) : hm.C2(hm.A2(str));
                this.N = r;
                str2 = r;
            } else if (chat != null) {
                if (str == null) {
                    str = chat.title;
                }
                String C2 = hm.C2(hm.A2(str));
                this.N = C2;
                str2 = C2;
            } else {
                this.N = "";
                str2 = str4;
            }
            String str7 = this.M;
            CharSequence charSequence4 = str2;
            if (str7 != null) {
                charSequence4 = hm.u1(str2, str7, wqbVar);
            }
            if (charSequence4 != null) {
                try {
                    z2 = false;
                    try {
                        charSequence4 = uw3.m(charSequence4, yoaVar2.getPaint().getFontMetricsInt(), false, r10, 0);
                    } catch (Exception unused3) {
                    }
                } catch (Exception unused4) {
                }
                yoaVar2.l(charSequence4, z2);
            }
            z2 = false;
            yoaVar2.l(charSequence4, z2);
        }
        long c3 = user != null ? fh3.c(user) : chat != null ? fh3.c(chat) : 0L;
        um umVar = this.w;
        if (c3 == 0) {
            umVar.g(r10, false);
            yoaVar2.setLeftDrawable((Drawable) r10);
        } else {
            umVar.j(c3, false);
            umVar.k(Integer.valueOf(brb.v0(brb.z9, wqbVar)));
            yoaVar2.setLeftDrawable(umVar);
        }
        int i5 = this.Q;
        if (user != null) {
            ye7.t1(i5);
            if (ye7.G2(user) && !ye7.t1(i5).N3()) {
                if (fh3.f(user.emoji_status) != 0) {
                    long f = fh3.f(user.emoji_status);
                    um umVar2 = this.x;
                    umVar2.j(f, false);
                    umVar2.k(Integer.valueOf(brb.v0(brb.z9, wqbVar)));
                    yoaVar2.i(umVar2);
                } else {
                    if (this.s == null) {
                        this.s = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                        vdc vdcVar = new vdc(hm.L(14.0f), hm.L(14.0f), this.s);
                        this.s = vdcVar;
                        asb.x(this, vdcVar, brb.z9, wqbVar, PorterDuff.Mode.MULTIPLY);
                    }
                    yoaVar2.i(this.s);
                }
                yoaVar2.setRightDrawableTopPadding(-hm.L(0.5f));
                if (this.J == null) {
                    yoaVar.setTextColor(this.R);
                    CharSequence charSequence5 = this.J;
                    String str8 = this.M;
                    if (str8 != null) {
                        charSequence5 = hm.u1(charSequence5, str8, wqbVar);
                    }
                    i2 = 0;
                    yoaVar.l(charSequence5, false);
                } else if (user == null) {
                    i2 = 0;
                } else if (user.bot) {
                    yoaVar.setTextColor(this.R);
                    if (user.bot_chat_history || ((textView = this.n) != null && textView.getVisibility() == 0)) {
                        i2 = 0;
                        yoaVar.l(nd6.M0(2131752895, r10), false);
                    } else {
                        i2 = 0;
                        yoaVar.l(nd6.M0(2131752896, r10), false);
                    }
                } else if (user.id == aec.h(i5).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || ye7.t1(i5).a0.containsKey(Long.valueOf(user.id)))) {
                    i2 = 0;
                    yoaVar.setTextColor(this.S);
                    yoaVar.l(nd6.M0(2131747521, r10), false);
                } else {
                    yoaVar.setTextColor(this.R);
                    i2 = 0;
                    yoaVar.l(nd6.d0(i5, user, r10, r10), false);
                }
                imageView = this.d;
                if (imageView.getVisibility() != 0) {
                    imageView.setVisibility(8);
                    imageView.setImageResource(i2);
                } else {
                    imageView.getVisibility();
                }
                this.P = fileLocation;
                if (user == null) {
                    df0Var.g(user, rc0Var);
                } else if (chat != null) {
                    df0Var.g(chat, rc0Var);
                } else {
                    df0Var.setImageDrawable(rc0Var);
                }
                df0Var.setRoundRadius(!this.W ? hm.L(12.777778f) : (chat == null || !chat.forum) ? hm.L(24.0f) : hm.L(14.0f));
                asb.W(yoaVar2, brb.G6, wqbVar);
            }
        }
        yoaVar2.i(r10);
        yoaVar2.setRightDrawableTopPadding(0);
        if (this.J == null) {
        }
        imageView = this.d;
        if (imageView.getVisibility() != 0) {
        }
        this.P = fileLocation;
        if (user == null) {
        }
        df0Var.setRoundRadius(!this.W ? hm.L(12.777778f) : (chat == null || !chat.forum) ? hm.L(24.0f) : hm.L(14.0f));
        asb.W(yoaVar2, brb.G6, wqbVar);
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
        op7.e().b(this, op7.l4);
        this.x.a();
        this.w.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.e().n(this, op7.l4);
        this.x.b();
        this.w.b();
        this.U.g();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.T) {
            canvas.drawLine(nd6.a0 ? 0.0f : hm.L(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (nd6.a0 ? hm.L(68.0f) : 0), getMeasuredHeight() - 1, brb.j0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        CheckBoxSquare checkBoxSquare = this.f;
        if (checkBoxSquare == null || checkBoxSquare.getVisibility() != 0) {
            vh2 vh2Var = this.e;
            if (vh2Var != null && vh2Var.getVisibility() == 0) {
                accessibilityNodeInfo.setCheckable(true);
                accessibilityNodeInfo.setChecked(vh2Var.a.q);
                accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            }
        } else {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(checkBoxSquare.h);
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        }
        StringBuilder sb = new StringBuilder();
        yoa yoaVar = this.b;
        if (yoaVar != null) {
            CharSequence text = yoaVar.getText();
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
        yoa yoaVar2 = this.c;
        if (yoaVar2 != null) {
            CharSequence text3 = yoaVar2.getText();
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(this.a0 ? 56.0f : 58.0f) + (this.T ? 1 : 0), TLObject.FLAG_30));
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
        this.a0 = true;
        yoa yoaVar = this.b;
        yoaVar.setTextSize(15);
        boolean z = nd6.a0;
        yoaVar.setLayoutParams(dve.d(-1, 20.0f, (z ? 5 : 3) | 48, z ? 30.0f : i + 66, 10.0f, z ? i + 66 : 30.0f, 0.0f));
        yoa yoaVar2 = this.c;
        yoaVar2.setTextSize(13);
        boolean z2 = nd6.a0;
        yoaVar2.setLayoutParams(dve.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 30.0f : i + 66, 32.0f, z2 ? i + 66 : 30.0f, 0.0f));
        int L = hm.L(22.0f);
        mc0 mc0Var = this.a;
        mc0Var.setRoundRadius(L);
        boolean z3 = nd6.a0;
        mc0Var.setLayoutParams(dve.d(44, 44.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 8, 6.0f, z3 ? i + 8 : 0.0f, 0.0f));
        vh2 vh2Var = this.e;
        if (vh2Var != null) {
            boolean z4 = nd6.a0;
            vh2Var.setLayoutParams(dve.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : i + 37, 32.0f, z4 ? i + 37 : 0.0f, 0.0f));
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
            s1f.a(this.y);
            this.y.setImageResource(R.drawable.ic_close_white);
            ImageView imageView3 = this.y;
            int i = brb.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            wqb wqbVar = this.E;
            asb.s(imageView3, i, wqbVar, mode);
            ImageView imageView4 = this.y;
            int i2 = brb.i6;
            asb.R(imageView4, brb.f0(brb.v0(i2, wqbVar), 5, -1), null, asb.M(i2), wqbVar);
            ImageView imageView5 = this.y;
            boolean z = nd6.a0;
            addView(imageView5, dve.d(30, 30.0f, (z ? 3 : 5) | 16, z ? 14.0f : 0.0f, 0.0f, z ? 0.0f : 14.0f, 0.0f));
        }
        this.y.setOnClickListener(onClickListener);
    }

    public void setCurrentId(int i) {
        this.K = i;
    }

    public void setNameTypeface(Typeface typeface) {
        this.b.setTypeface(typeface);
    }

    public void setQuery(String str) {
        this.M = str;
        i(0);
    }

    public void setSelfAsSavedMessages(boolean z) {
        this.L = z;
    }

    @Override // tqb
    public final void updateColors() {
        try {
            int i = this.R;
            int i2 = this.S;
            wqb wqbVar = this.E;
            if (!this.b0) {
                this.R = brb.v0(brb.y6, wqbVar);
                this.S = brb.v0(brb.Zl, wqbVar);
            }
            yoa yoaVar = this.c;
            if (yoaVar != null) {
                int textColor = yoaVar.getTextColor();
                if (textColor == i2 && i2 != i) {
                    yoaVar.setTextColor(this.S);
                } else if (textColor == i) {
                    yoaVar.setTextColor(this.R);
                }
            }
            mc0 mc0Var = this.a;
            if (mc0Var != null) {
                mc0Var.invalidate();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public xdc(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
