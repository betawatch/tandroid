// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vd7 extends LinearLayout {
    public final vg0 a;
    public final ac b;
    public final TextView c;
    public final je0 d;
    public final bqd e;
    public Drawable f;
    public boolean h;
    public boolean n;

    public vd7(Context context, bqd bqdVar) {
        super(context);
        this.h = false;
        this.e = bqdVar;
        setOrientation(0);
        je0 je0Var = new je0((bqd) null);
        this.d = je0Var;
        je0Var.s(an.M(18.0f));
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        vg0Var.setRoundRadius(an.M(14.0f));
        addView(vg0Var, hyg.k(8.0f, 4.0f, 0.0f, 0.0f, 28, 28));
        ac acVar = new ac(context, (byte) 26);
        this.b = acVar;
        hrd.X(acVar, fqd.A6, bqdVar);
        acVar.setTextSize(1, 15.0f);
        acVar.setSingleLine(true);
        acVar.setGravity(3);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        acVar.setEllipsize(truncateAt);
        addView(acVar, hyg.t(-2, -2, 16, 12, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        hrd.X(textView, fqd.u6, bqdVar);
        textView.setTextSize(1, 15.0f);
        textView.setSingleLine(true);
        textView.setGravity(3);
        textView.setEllipsize(truncateAt);
        addView(textView, hyg.t(-2, -2, 16, 12, 0, 8, 0));
    }

    public final void a() {
        this.b.setPadding(0, 0, 0, 0);
        Drawable drawable = this.f;
        if (drawable != null) {
            if (drawable instanceof pn) {
                ((pn) drawable).o(this);
            }
            this.f = null;
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Drawable drawable = this.f;
        if (drawable != null) {
            int M = an.M(drawable instanceof pn ? 24.0f : 20.0f);
            int M2 = an.M(this.f instanceof pn ? -2.0f : 0.0f);
            Drawable drawable2 = this.f;
            ac acVar = this.b;
            drawable2.setBounds(acVar.getLeft() + M2, ((acVar.getBottom() + acVar.getTop()) - M) / 2, acVar.getLeft() + M2 + M, ((acVar.getBottom() + acVar.getTop()) + M) / 2);
            Drawable drawable3 = this.f;
            if (drawable3 instanceof pn) {
                ((pn) drawable3).p(System.currentTimeMillis());
            }
            this.f.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.b.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.n = true;
        Drawable drawable = this.f;
        if (drawable instanceof pn) {
            ((pn) drawable).b(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n = false;
        Drawable drawable = this.f;
        if (drawable instanceof pn) {
            ((pn) drawable).o(this);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.h) {
            canvas.drawLine(an.M(52.0f), getHeight() - 1, getWidth() - an.M(8.0f), getHeight() - 1, fqd.h0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(36.0f), TLObject.FLAG_30));
    }

    public void setChat(TLRPC.Chat chat) {
        a();
        ac acVar = this.b;
        TextView textView = this.c;
        vg0 vg0Var = this.a;
        if (chat == null) {
            acVar.setText("");
            textView.setText("");
            vg0Var.setImageDrawable(null);
            return;
        }
        je0 je0Var = this.d;
        je0Var.p(chat);
        TLRPC.ChatPhoto chatPhoto = chat.photo;
        if (chatPhoto == null || chatPhoto.photo_small == null) {
            vg0Var.setImageDrawable(je0Var);
        } else {
            vg0Var.g(chat, je0Var);
        }
        acVar.setText(chat.title);
        String K = xg2.K(chat, false);
        if (K != null) {
            textView.setText("@".concat(K));
        } else {
            textView.setText("");
        }
        vg0Var.setVisibility(0);
        textView.setVisibility(0);
    }

    public void setDivider(boolean z) {
        if (z != this.h) {
            this.h = z;
            setWillNotDraw(!z);
            invalidate();
        }
    }

    public void setEmojiSuggestion(y47 y47Var) {
        this.a.setVisibility(4);
        this.c.setVisibility(4);
        String str = y47Var.a;
        if (str == null || !str.startsWith("animated_")) {
            this.f = o24.g(y47Var.a);
        } else {
            try {
                Drawable drawable = this.f;
                if (drawable instanceof pn) {
                    ((pn) drawable).o(this);
                    this.f = null;
                }
                pn m = pn.m(aee.w0, Long.parseLong(y47Var.a.substring(9)), null, 0);
                this.f = m;
                if (this.n) {
                    m.b(this);
                }
            } catch (Exception unused) {
                this.f = o24.g(y47Var.a);
            }
        }
        Drawable drawable2 = this.f;
        ac acVar = this.b;
        if (drawable2 != null) {
            acVar.setPadding(an.M(22.0f), 0, 0, 0);
            StringBuilder sb = new StringBuilder();
            sb.append(":  ");
            sb.append(y47Var.b);
            acVar.setText(sb);
            return;
        }
        acVar.setPadding(0, 0, 0, 0);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(y47Var.a);
        sb2.append(":  ");
        sb2.append(y47Var.b);
        acVar.setText(sb2);
    }

    public void setIsDarkTheme(boolean z) {
        TextView textView = this.c;
        ac acVar = this.b;
        if (z) {
            hrd.q(acVar);
            hrd.q(textView);
            acVar.setTextColor(-1);
            textView.setTextColor(-4473925);
            return;
        }
        int i = fqd.A6;
        bqd bqdVar = this.e;
        hrd.X(acVar, i, bqdVar);
        hrd.X(textView, fqd.u6, bqdVar);
    }

    public void setText(String str) {
        a();
        this.a.setVisibility(4);
        this.c.setVisibility(4);
        this.b.setText(str);
    }

    public void setUser(TLRPC.User user) {
        a();
        ac acVar = this.b;
        TextView textView = this.c;
        vg0 vg0Var = this.a;
        if (user == null) {
            acVar.setText("");
            textView.setText("");
            vg0Var.setImageDrawable(null);
            return;
        }
        je0 je0Var = this.d;
        je0Var.q(user);
        TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
        if (userProfilePhoto == null || userProfilePhoto.photo_small == null) {
            vg0Var.setImageDrawable(je0Var);
        } else {
            vg0Var.g(user, je0Var);
        }
        acVar.setText(nee.r(user));
        if (nee.p(user) != null) {
            textView.setText("@" + nee.p(user));
        } else {
            textView.setText("");
        }
        vg0Var.setVisibility(0);
        textView.setVisibility(0);
    }
}
