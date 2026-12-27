// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xge extends Drawable implements xn, o00, m28 {
    public final cd5 a;
    public final byte b;
    public float c;
    public final boolean d;
    public ImageReceiver e;
    public final HashSet f;
    public final pn h;
    public final wge n;
    public final ImageReceiver r;
    public final int s;
    public boolean w;
    public final TLRPC.TL_videoSizeStickerMarkup x;

    /* JADX WARN: Multi-variable type inference failed */
    public xge(TLRPC.VideoSize videoSize, boolean z, int i) {
        cd5 cd5Var = new cd5();
        this.a = cd5Var;
        this.f = new HashSet();
        this.r = new ImageReceiver(null);
        this.s = aee.w0;
        this.b = i;
        this.d = z;
        cd5Var.d(fr2.p(videoSize.background_colors.get(0).intValue(), q28.d4), videoSize.background_colors.size() > 1 ? fr2.p(videoSize.background_colors.get(1).intValue(), q28.d4) : 0, videoSize.background_colors.size() > 2 ? fr2.p(videoSize.background_colors.get(2).intValue(), q28.d4) : 0, videoSize.background_colors.size() > 3 ? fr2.p(videoSize.background_colors.get(3).intValue(), q28.d4) : 0);
        if (videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) {
            pn pnVar = new pn((i == 1 && z) ? 7 : i == 2 ? 15 : 8, aee.w0, ((TLRPC.TL_videoSizeEmojiMarkup) videoSize).emoji_id);
            this.h = pnVar;
            pnVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            return;
        }
        if (videoSize instanceof TLRPC.TL_videoSizeStickerMarkup) {
            this.x = (TLRPC.TL_videoSizeStickerMarkup) videoSize;
            wge wgeVar = new wge(this);
            this.n = wgeVar;
            wgeVar.N0 = true;
            if (i == 1) {
                wgeVar.M(2);
            }
            d();
        }
    }

    @Override // o00
    public final void b(ImageReceiver imageReceiver) {
        HashSet hashSet = this.f;
        hashSet.remove(imageReceiver);
        if (hashSet.isEmpty()) {
            pn pnVar = this.h;
            if (pnVar != null) {
                pnVar.n(this);
            }
            wge wgeVar = this.n;
            if (wgeVar != null) {
                wgeVar.J();
            }
            ImageReceiver imageReceiver2 = this.r;
            if (imageReceiver2 != null) {
                imageReceiver2.J();
            }
        }
        if (this.x != null) {
            q28.f(this.s).n(this, q28.D0);
        }
    }

    @Override // o00
    public final void c(ImageReceiver imageReceiver) {
        if (imageReceiver != null) {
            this.c = imageReceiver.a1[0];
            HashSet hashSet = this.f;
            if (hashSet.isEmpty()) {
                pn pnVar = this.h;
                if (pnVar != null) {
                    pnVar.a(this);
                }
                wge wgeVar = this.n;
                if (wgeVar != null) {
                    wgeVar.H();
                }
                ImageReceiver imageReceiver2 = this.r;
                if (imageReceiver2 != null) {
                    imageReceiver2.H();
                }
            }
            hashSet.add(imageReceiver);
            if (this.x != null) {
                q28.f(this.s).b(this, q28.D0);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() {
        TLRPC.Document document;
        String str;
        String str2;
        String str3;
        c57 e0 = c57.e0(this.s);
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup = this.x;
        TLRPC.TL_messages_stickerSet o0 = e0.o0(tL_videoSizeStickerMarkup.stickerset, false);
        if (o0 != null) {
            this.w = true;
            for (int i = 0; i < o0.documents.size(); i++) {
                if (o0.documents.get(i).id == tL_videoSizeStickerMarkup.sticker_id) {
                    TLRPC.Document document2 = o0.documents.get(i);
                    boolean z = this.d;
                    byte b = this.b;
                    if (z && b == 1) {
                        str3 = "50_50";
                    } else {
                        if (b != 2) {
                            document = null;
                            str = null;
                            str2 = "50_50_firstframe";
                            this.n.X(mz5.b(document2), str2, mz5.b(document), str, null, null, aw3.f(document2, fqd.g6, 0.2f, null), 0L, "tgs", document2, 0);
                            if (b != 3) {
                                this.r.Y(mz5.b(document2), "100_100", null, null, null, 0L, "tgs", document2, 0);
                                return;
                            }
                            return;
                        }
                        str3 = "100_100";
                    }
                    str2 = str3;
                    str = "50_50_firstframe";
                    document = document2;
                    this.n.X(mz5.b(document2), str2, mz5.b(document), str, null, null, aw3.f(document2, fqd.g6, 0.2f, null), 0L, "tgs", document2, 0);
                    if (b != 3) {
                    }
                }
            }
        }
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != q28.D0 || this.w) {
            return;
        }
        d();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float f = getBounds().left;
        float f2 = getBounds().top;
        float f3 = getBounds().right;
        float f4 = getBounds().bottom;
        cd5 cd5Var = this.a;
        cd5Var.b(f, f2, f3, f4);
        Paint paint = cd5Var.c;
        if (this.e != null) {
            this.c = r1.a1[0];
        }
        float f5 = this.c;
        if (f5 == 0.0f) {
            canvas.drawRect(getBounds(), paint);
        } else {
            canvas.drawRoundRect(cd5Var.h, f5, f5, paint);
        }
        int centerX = getBounds().centerX();
        int centerY = getBounds().centerY();
        int width = ((int) (getBounds().width() * 0.7f)) >> 1;
        pn pnVar = this.h;
        if (pnVar != null) {
            gn gnVar = pnVar.k;
            if (gnVar != null) {
                gnVar.p0((int) ((width << 1) * 0.13f));
            }
            pnVar.setBounds(centerX - width, centerY - width, centerX + width, centerY + width);
            pnVar.draw(canvas);
        }
        wge wgeVar = this.n;
        if (wgeVar != null) {
            float f6 = width << 1;
            wgeVar.p0((int) (0.13f * f6));
            wgeVar.h0(centerX - width, centerY - width, f6, f6);
            wgeVar.g(canvas);
        }
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup;
        if (this == obj) {
            return true;
        }
        if (obj == null || xge.class != obj.getClass()) {
            return false;
        }
        xge xgeVar = (xge) obj;
        pn pnVar = xgeVar.h;
        if (this.b != xgeVar.b) {
            return false;
        }
        cd5 cd5Var = this.a;
        int i = cd5Var.d;
        cd5 cd5Var2 = xgeVar.a;
        if (i != cd5Var2.d || cd5Var.e != cd5Var2.e || cd5Var.f != cd5Var2.f || cd5Var.g != cd5Var2.g) {
            return false;
        }
        pn pnVar2 = this.h;
        if (pnVar2 != null && pnVar != null) {
            return pnVar2.h() == pnVar.h();
        }
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup2 = this.x;
        return tL_videoSizeStickerMarkup2 != null && (tL_videoSizeStickerMarkup = xgeVar.x) != null && tL_videoSizeStickerMarkup2.stickerset.id == tL_videoSizeStickerMarkup.stickerset.id && tL_videoSizeStickerMarkup2.sticker_id == tL_videoSizeStickerMarkup.sticker_id;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // xn
    public final void invalidate() {
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((ImageReceiver) it.next()).invalidate();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a.c.setAlpha(i);
        pn pnVar = this.h;
        if (pnVar != null) {
            pnVar.setAlpha(i);
        }
    }

    @Override // o00
    public final void a(ti9 ti9Var) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
