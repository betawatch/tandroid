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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ykc extends Drawable implements mm, zy, nt7 {
    public final h55 a;
    public final byte b;
    public float c;
    public final boolean d;
    public ImageReceiver e;
    public final HashSet f;
    public final em h;
    public final xkc n;
    public final ImageReceiver r;
    public final int s;
    public boolean w;
    public final TLRPC.TL_videoSizeStickerMarkup x;

    /* JADX WARN: Multi-variable type inference failed */
    public ykc(TLRPC.VideoSize videoSize, boolean z, int i) {
        h55 h55Var = new h55();
        this.a = h55Var;
        this.f = new HashSet();
        this.r = new ImageReceiver(null);
        this.s = nic.t0;
        this.b = i;
        this.d = z;
        h55Var.d(mo2.o(videoSize.background_colors.get(0).intValue(), rt7.d4), videoSize.background_colors.size() > 1 ? mo2.o(videoSize.background_colors.get(1).intValue(), rt7.d4) : 0, videoSize.background_colors.size() > 2 ? mo2.o(videoSize.background_colors.get(2).intValue(), rt7.d4) : 0, videoSize.background_colors.size() > 3 ? mo2.o(videoSize.background_colors.get(3).intValue(), rt7.d4) : 0);
        if (videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) {
            em emVar = new em((i == 1 && z) ? 7 : i == 2 ? 15 : 8, nic.t0, ((TLRPC.TL_videoSizeEmojiMarkup) videoSize).emoji_id);
            this.h = emVar;
            emVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            return;
        }
        if (videoSize instanceof TLRPC.TL_videoSizeStickerMarkup) {
            this.x = (TLRPC.TL_videoSizeStickerMarkup) videoSize;
            xkc xkcVar = new xkc(this);
            this.n = xkcVar;
            xkcVar.K0 = true;
            if (i == 1) {
                xkcVar.N(2);
            }
            d();
        }
    }

    @Override // zy
    public final void b(ImageReceiver imageReceiver) {
        HashSet hashSet = this.f;
        hashSet.remove(imageReceiver);
        if (hashSet.isEmpty()) {
            em emVar = this.h;
            if (emVar != null) {
                emVar.n(this);
            }
            xkc xkcVar = this.n;
            if (xkcVar != null) {
                xkcVar.K();
            }
            ImageReceiver imageReceiver2 = this.r;
            if (imageReceiver2 != null) {
                imageReceiver2.K();
            }
        }
        if (this.x != null) {
            rt7.f(this.s).n(this, rt7.D0);
        }
    }

    @Override // zy
    public final void c(ImageReceiver imageReceiver) {
        if (imageReceiver != null) {
            this.c = imageReceiver.X0[0];
            HashSet hashSet = this.f;
            if (hashSet.isEmpty()) {
                em emVar = this.h;
                if (emVar != null) {
                    emVar.a(this);
                }
                xkc xkcVar = this.n;
                if (xkcVar != null) {
                    xkcVar.I();
                }
                ImageReceiver imageReceiver2 = this.r;
                if (imageReceiver2 != null) {
                    imageReceiver2.I();
                }
            }
            hashSet.add(imageReceiver);
            if (this.x != null) {
                rt7.f(this.s).b(this, rt7.D0);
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
        sw6 d0 = sw6.d0(this.s);
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup = this.x;
        TLRPC.TL_messages_stickerSet n0 = d0.n0(tL_videoSizeStickerMarkup.stickerset, false);
        if (n0 != null) {
            this.w = true;
            for (int i = 0; i < n0.documents.size(); i++) {
                if (n0.documents.get(i).id == tL_videoSizeStickerMarkup.sticker_id) {
                    TLRPC.Document document2 = n0.documents.get(i);
                    boolean z = this.d;
                    byte b = this.b;
                    if (z && b == 1) {
                        str3 = "50_50";
                    } else {
                        if (b != 2) {
                            document = null;
                            str = null;
                            str2 = "50_50_firstframe";
                            this.n.Y(lr5.b(document2), str2, lr5.b(document), str, null, null, nr3.f(document2, lvb.m6, 0.2f, null), 0L, "tgs", document2, 0);
                            if (b != 3) {
                                this.r.Z(lr5.b(document2), "100_100", null, null, null, 0L, "tgs", document2, 0);
                                return;
                            }
                            return;
                        }
                        str3 = "100_100";
                    }
                    str2 = str3;
                    str = "50_50_firstframe";
                    document = document2;
                    this.n.Y(lr5.b(document2), str2, lr5.b(document), str, null, null, nr3.f(document2, lvb.m6, 0.2f, null), 0L, "tgs", document2, 0);
                    if (b != 3) {
                    }
                }
            }
        }
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != rt7.D0 || this.w) {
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
        h55 h55Var = this.a;
        h55Var.b(f, f2, f3, f4);
        Paint paint = h55Var.c;
        if (this.e != null) {
            this.c = r1.X0[0];
        }
        float f5 = this.c;
        if (f5 == 0.0f) {
            canvas.drawRect(getBounds(), paint);
        } else {
            canvas.drawRoundRect(h55Var.h, f5, f5, paint);
        }
        int centerX = getBounds().centerX();
        int centerY = getBounds().centerY();
        int width = ((int) (getBounds().width() * 0.7f)) >> 1;
        em emVar = this.h;
        if (emVar != null) {
            vl vlVar = emVar.k;
            if (vlVar != null) {
                vlVar.q0((int) ((width << 1) * 0.13f));
            }
            emVar.setBounds(centerX - width, centerY - width, centerX + width, centerY + width);
            emVar.draw(canvas);
        }
        xkc xkcVar = this.n;
        if (xkcVar != null) {
            float f6 = width << 1;
            xkcVar.q0((int) (0.13f * f6));
            xkcVar.i0(centerX - width, centerY - width, f6, f6);
            xkcVar.h(canvas, null);
        }
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup;
        if (this == obj) {
            return true;
        }
        if (obj == null || ykc.class != obj.getClass()) {
            return false;
        }
        ykc ykcVar = (ykc) obj;
        em emVar = ykcVar.h;
        if (this.b != ykcVar.b) {
            return false;
        }
        h55 h55Var = this.a;
        int i = h55Var.d;
        h55 h55Var2 = ykcVar.a;
        if (i != h55Var2.d || h55Var.e != h55Var2.e || h55Var.f != h55Var2.f || h55Var.g != h55Var2.g) {
            return false;
        }
        em emVar2 = this.h;
        if (emVar2 != null && emVar != null) {
            return emVar2.h() == emVar.h();
        }
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup2 = this.x;
        return tL_videoSizeStickerMarkup2 != null && (tL_videoSizeStickerMarkup = ykcVar.x) != null && tL_videoSizeStickerMarkup2.stickerset.id == tL_videoSizeStickerMarkup.stickerset.id && tL_videoSizeStickerMarkup2.sticker_id == tL_videoSizeStickerMarkup.sticker_id;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // mm
    public final void invalidate() {
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((ImageReceiver) it.next()).invalidate();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a.c.setAlpha(i);
        em emVar = this.h;
        if (emVar != null) {
            emVar.setAlpha(i);
        }
    }

    @Override // zy
    public final void a(x89 x89Var) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
