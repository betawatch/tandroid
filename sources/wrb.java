// default package

import android.graphics.Typeface;
import android.text.TextPaint;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class wrb {
    public int a;
    public int b;
    public int c;
    public TLRPC.MessageEntity d;
    public boolean e;

    public wrb(wrb wrbVar) {
        this.a = wrbVar.a;
        this.b = wrbVar.b;
        this.c = wrbVar.c;
        this.d = wrbVar.d;
        this.e = wrbVar.e;
    }

    public final void a(TextPaint textPaint) {
        Typeface b = b();
        if (b != null) {
            textPaint.setTypeface(b);
        }
        if ((this.a & 16) != 0) {
            textPaint.setFlags(textPaint.getFlags() | 8);
        } else {
            textPaint.setFlags(textPaint.getFlags() & (-9));
        }
        int i = this.a;
        if ((i & 8) == 0 && (i & TLObject.FLAG_13) == 0) {
            textPaint.setFlags(textPaint.getFlags() & (-17));
        } else {
            textPaint.setFlags(textPaint.getFlags() | 16);
        }
        if ((this.a & 512) != 0) {
            textPaint.bgColor = etb.w0(null, etb.R9, false);
        }
        int i2 = this.a;
        if ((i2 & TLObject.FLAG_13) != 0) {
            textPaint.setColor(etb.w0(null, etb.q7, false));
        } else if ((i2 & TLObject.FLAG_12) != 0) {
            textPaint.setColor(etb.w0(null, etb.Fi, false));
        }
    }

    public final Typeface b() {
        boolean z = this.e;
        int i = this.a;
        if (z) {
            return (i & 2) != 0 ? gl.o1("fonts/mw_bolditalic.ttf") : gl.o1("fonts/mw_bold.ttf");
        }
        if ((i & 4) != 0 || (i & 2048) != 0) {
            return Typeface.MONOSPACE;
        }
        int i2 = i & 1;
        int i3 = i & 2;
        if (i2 != 0) {
            return i3 != 0 ? gl.o1("fonts/rmediumitalic.ttf") : gl.o();
        }
        if (i3 != 0) {
            return gl.o1("fonts/ritalic.ttf");
        }
        return null;
    }

    public final void c(wrb wrbVar) {
        TLRPC.MessageEntity messageEntity;
        this.a |= wrbVar.a;
        if (this.d != null || (messageEntity = wrbVar.d) == null) {
            return;
        }
        this.d = messageEntity;
    }
}
