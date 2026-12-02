// default package

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class zj1 {
    public final yc2 a;
    public final bc0[] b;
    public final ImageReceiver[] c;
    public final TextPaint d;
    public final CharSequence e;
    public StaticLayout f;
    public final boolean g;
    public final Drawable h;
    public final Paint i;
    public final Paint j;
    public final upb k;
    public boolean l;
    public boolean m;
    public final h51 n;
    public final TLObject o;
    private Path p;

    public zj1(yc2 yc2Var, TLObject[] tLObjectArr, int i) {
        TLObject tLObject;
        this.d = new TextPaint(1);
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = yc2Var;
        this.o = tLObjectArr[0];
        this.n = new yj1(yc2Var, yc2Var, (byte) 0);
        this.c = new ImageReceiver[3];
        this.b = new bc0[3];
        for (int i2 = 0; i2 < 3; i2++) {
            this.c[i2] = new ImageReceiver(yc2Var);
            this.c[i2].p0(yc2Var);
            this.c[i2].q0(gl.M(54.0f));
            this.b[i2] = new bc0((atb) null);
            if (i2 >= tLObjectArr.length || (tLObject = tLObjectArr[i2]) == null) {
                Paint paint = new Paint(1);
                int[] iArr = {etb.v(etb.v0(etb.ra, yc2Var.dc), etb.p1(0.5f, etb.v0(etb.y6, yc2Var.dc)))};
                paint.setColor(iArr[0]);
                this.c[i2].g0(new gc(yc2Var, iArr, paint));
            } else {
                this.b[i2].o(tLObject);
                this.c[i2].U(tLObjectArr[i2], this.b[i2], null);
            }
        }
        if (yc2Var.O0) {
            a();
        }
        this.d.setTextSize(gl.M(11.0f));
        boolean p = dgc.h(yc2Var.a6).p();
        this.e = ue6.M0(p ? 2131748073 : 2131743496, null);
        this.i.setStyle(Paint.Style.STROKE);
        this.g = true;
        this.h = p ? null : yc2Var.getContext().getResources().getDrawable(R.drawable.mini_switch_lock).mutate();
        if (b(this.o) == null) {
            this.k = null;
        } else {
            this.k = new upb(nm9.j(i, "+"), 9.33f, gl.o());
        }
    }

    public static String b(TLObject tLObject) {
        int i;
        if (tLObject instanceof TLRPC.Chat) {
            int i2 = ((TLRPC.Chat) tLObject).participants_count;
            if (i2 > 1) {
                return ue6.S(null, i2);
            }
        } else if ((tLObject instanceof TLRPC.User) && (i = ((TLRPC.User) tLObject).bot_active_users) > 1) {
            return ue6.S(null, i);
        }
        return null;
    }

    public final void a() {
        int i = 0;
        while (true) {
            ImageReceiver[] imageReceiverArr = this.c;
            if (i >= imageReceiverArr.length) {
                return;
            }
            imageReceiverArr[i].I();
            i++;
        }
    }

    public zj1(yc2 yc2Var, TLObject tLObject) {
        CharSequence charSequence;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = yc2Var;
        this.o = tLObject;
        this.n = new yj1(yc2Var, yc2Var, (byte) 1);
        ImageReceiver[] imageReceiverArr = {r3};
        this.c = imageReceiverArr;
        ImageReceiver imageReceiver = new ImageReceiver(yc2Var);
        imageReceiver.p0(yc2Var);
        imageReceiverArr[0].q0(gl.M(54.0f));
        if (yc2Var.O0) {
            a();
        }
        bc0[] bc0VarArr = {r3};
        this.b = bc0VarArr;
        bc0 bc0Var = new bc0((atb) null);
        bc0Var.o(tLObject);
        imageReceiverArr[0].U(tLObject, bc0VarArr[0], null);
        textPaint.setTextSize(gl.M(11.0f));
        if (tLObject instanceof TLRPC.Chat) {
            charSequence = ((TLRPC.Chat) tLObject).title;
        } else if (tLObject instanceof TLRPC.User) {
            charSequence = rgc.r((TLRPC.User) tLObject);
        } else {
            charSequence = "";
        }
        try {
            charSequence = yw3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        this.e = charSequence;
        this.i.setStyle(Paint.Style.STROKE);
        this.g = false;
        this.h = yc2Var.getContext().getResources().getDrawable(R.drawable.mini_reply_user).mutate();
        if (b(tLObject) == null) {
            this.k = null;
        } else {
            this.k = new upb(b(tLObject), 9.33f, gl.o());
        }
    }
}
