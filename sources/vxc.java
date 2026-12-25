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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class vxc extends Drawable implements zn, q00, r28 {
    public final gd5 a;
    public final byte b;
    public float c;
    public final boolean d;
    public ImageReceiver e;
    public final HashSet f;
    public final rn h;
    public final uxc n;
    public final ImageReceiver r;
    public final int s;
    public boolean w;
    public final TLRPC.TL_videoSizeStickerMarkup x;

    /* JADX WARN: Multi-variable type inference failed */
    public vxc(TLRPC.VideoSize videoSize, boolean z, int i) {
        gd5 gd5Var = new gd5();
        this.a = gd5Var;
        this.f = new HashSet();
        this.r = new ImageReceiver(null);
        this.s = yuc.w0;
        this.b = i;
        this.d = z;
        gd5Var.d(mr2.p(videoSize.background_colors.get(0).intValue(), v28.d4), videoSize.background_colors.size() > 1 ? mr2.p(videoSize.background_colors.get(1).intValue(), v28.d4) : 0, videoSize.background_colors.size() > 2 ? mr2.p(videoSize.background_colors.get(2).intValue(), v28.d4) : 0, videoSize.background_colors.size() > 3 ? mr2.p(videoSize.background_colors.get(3).intValue(), v28.d4) : 0);
        if (videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) {
            rn rnVar = new rn((i == 1 && z) ? 7 : i == 2 ? 15 : 8, yuc.w0, ((TLRPC.TL_videoSizeEmojiMarkup) videoSize).emoji_id);
            this.h = rnVar;
            rnVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            return;
        }
        if (videoSize instanceof TLRPC.TL_videoSizeStickerMarkup) {
            this.x = (TLRPC.TL_videoSizeStickerMarkup) videoSize;
            uxc uxcVar = new uxc(this);
            this.n = uxcVar;
            uxcVar.N0 = true;
            if (i == 1) {
                uxcVar.M(2);
            }
            d();
        }
    }

    @Override // q00
    public final void b(ImageReceiver imageReceiver) {
        HashSet hashSet = this.f;
        hashSet.remove(imageReceiver);
        if (hashSet.isEmpty()) {
            rn rnVar = this.h;
            if (rnVar != null) {
                rnVar.n(this);
            }
            uxc uxcVar = this.n;
            if (uxcVar != null) {
                uxcVar.J();
            }
            ImageReceiver imageReceiver2 = this.r;
            if (imageReceiver2 != null) {
                imageReceiver2.J();
            }
        }
        if (this.x != null) {
            v28.f(this.s).n(this, v28.D0);
        }
    }

    @Override // q00
    public final void c(ImageReceiver imageReceiver) {
        if (imageReceiver != null) {
            this.c = imageReceiver.a1[0];
            HashSet hashSet = this.f;
            if (hashSet.isEmpty()) {
                rn rnVar = this.h;
                if (rnVar != null) {
                    rnVar.a(this);
                }
                uxc uxcVar = this.n;
                if (uxcVar != null) {
                    uxcVar.H();
                }
                ImageReceiver imageReceiver2 = this.r;
                if (imageReceiver2 != null) {
                    imageReceiver2.H();
                }
            }
            hashSet.add(imageReceiver);
            if (this.x != null) {
                v28.f(this.s).b(this, v28.D0);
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
        i57 e0 = i57.e0(this.s);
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
                            this.n.X(tz5.b(document2), str2, tz5.b(document), str, null, null, fw3.f(document2, d7c.g6, 0.2f, null), 0L, "tgs", document2, 0);
                            if (b != 3) {
                                this.r.Y(tz5.b(document2), "100_100", null, null, null, 0L, "tgs", document2, 0);
                                return;
                            }
                            return;
                        }
                        str3 = "100_100";
                    }
                    str2 = str3;
                    str = "50_50_firstframe";
                    document = document2;
                    this.n.X(tz5.b(document2), str2, tz5.b(document), str, null, null, fw3.f(document2, d7c.g6, 0.2f, null), 0L, "tgs", document2, 0);
                    if (b != 3) {
                    }
                }
            }
        }
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != v28.D0 || this.w) {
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
        gd5 gd5Var = this.a;
        gd5Var.b(f, f2, f3, f4);
        Paint paint = gd5Var.c;
        if (this.e != null) {
            this.c = r1.a1[0];
        }
        float f5 = this.c;
        if (f5 == 0.0f) {
            canvas.drawRect(getBounds(), paint);
        } else {
            canvas.drawRoundRect(gd5Var.h, f5, f5, paint);
        }
        int centerX = getBounds().centerX();
        int centerY = getBounds().centerY();
        int width = ((int) (getBounds().width() * 0.7f)) >> 1;
        rn rnVar = this.h;
        if (rnVar != null) {
            in inVar = rnVar.k;
            if (inVar != null) {
                inVar.p0((int) ((width << 1) * 0.13f));
            }
            rnVar.setBounds(centerX - width, centerY - width, centerX + width, centerY + width);
            rnVar.draw(canvas);
        }
        uxc uxcVar = this.n;
        if (uxcVar != null) {
            float f6 = width << 1;
            uxcVar.p0((int) (0.13f * f6));
            uxcVar.h0(centerX - width, centerY - width, f6, f6);
            uxcVar.g(canvas);
        }
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup;
        if (this == obj) {
            return true;
        }
        if (obj == null || vxc.class != obj.getClass()) {
            return false;
        }
        vxc vxcVar = (vxc) obj;
        rn rnVar = vxcVar.h;
        if (this.b != vxcVar.b) {
            return false;
        }
        gd5 gd5Var = this.a;
        int i = gd5Var.d;
        gd5 gd5Var2 = vxcVar.a;
        if (i != gd5Var2.d || gd5Var.e != gd5Var2.e || gd5Var.f != gd5Var2.f || gd5Var.g != gd5Var2.g) {
            return false;
        }
        rn rnVar2 = this.h;
        if (rnVar2 != null && rnVar != null) {
            return rnVar2.h() == rnVar.h();
        }
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup2 = this.x;
        return tL_videoSizeStickerMarkup2 != null && (tL_videoSizeStickerMarkup = vxcVar.x) != null && tL_videoSizeStickerMarkup2.stickerset.id == tL_videoSizeStickerMarkup.stickerset.id && tL_videoSizeStickerMarkup2.sticker_id == tL_videoSizeStickerMarkup.sticker_id;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // zn
    public final void invalidate() {
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((ImageReceiver) it.next()).invalidate();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a.c.setAlpha(i);
        rn rnVar = this.h;
        if (rnVar != null) {
            rnVar.setAlpha(i);
        }
    }

    @Override // q00
    public final void a(yi9 yi9Var) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
