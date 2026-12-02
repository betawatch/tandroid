// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class xl {
    public static int m;
    public vl a;
    public Rect b;
    public ArrayList c;
    public View d;
    public long e;
    public boolean f;
    public boolean g;
    public int h;
    public boolean i;
    public ImageReceiver j;
    public int k;
    public long l;

    public static xl a(vl vlVar, boolean z, boolean z2) {
        int i = dgc.t0;
        xl xlVar = new xl();
        xlVar.b = new Rect();
        xlVar.c = new ArrayList();
        xlVar.g = true;
        xlVar.k = -1;
        xlVar.a = vlVar;
        xlVar.f = z;
        xlVar.h = i;
        xlVar.i = z2;
        xlVar.e = System.currentTimeMillis();
        if (z2 && mb6.e(4112)) {
            ImageReceiver imageReceiver = new ImageReceiver(null);
            xlVar.j = imageReceiver;
            if (z) {
                imageReceiver.b = true;
            }
        }
        return xlVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x018a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas) {
        float f;
        Rect rect = this.b;
        ImageReceiver imageReceiver = this.j;
        ArrayList arrayList = this.c;
        boolean z = this.f;
        if (z) {
            long currentTimeMillis = System.currentTimeMillis();
            if (arrayList.size() < 12) {
                long j = currentTimeMillis - this.e;
                if (j < 1500 && j > 200 && currentTimeMillis - this.l > 50 && ((int) Utilities.c.nextLong()) % 6 == 0) {
                    wl wlVar = new wl(this);
                    wlVar.a();
                    arrayList.add(wlVar);
                    this.l = currentTimeMillis;
                }
            }
        } else if (this.g) {
            for (int i = 0; i < 7; i++) {
                wl wlVar2 = new wl(this);
                wlVar2.a();
                arrayList.add(wlVar2);
            }
        }
        if (imageReceiver != null && this.i && (imageReceiver.y() == null || !imageReceiver.y().v())) {
            if (z) {
                canvas.save();
                canvas.translate(rect.width() / 3.0f, 0.0f);
                imageReceiver.h(canvas, null);
                canvas.restore();
            } else {
                imageReceiver.h(canvas, null);
            }
        }
        canvas.save();
        canvas.translate(rect.left, rect.top);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            wl wlVar3 = (wl) arrayList.get(i2);
            float min = (Math.min(40.0f, 1000.0f / gl.r) / wlVar3.i) + wlVar3.h;
            wlVar3.h = min;
            float i3 = Utilities.i(min, 1.0f, 0.0f);
            wlVar3.h = i3;
            q53 q53Var = q53.g;
            float interpolation = q53Var.getInterpolation(i3);
            float S1 = gl.S1(wlVar3.a, wlVar3.c, interpolation);
            xl xlVar = wlVar3.l;
            vl vlVar = xlVar.a;
            float f2 = wlVar3.h;
            float S12 = f2 < 0.3f ? gl.S1(wlVar3.b, wlVar3.d, q53Var.getInterpolation(f2 / 0.3f)) : gl.S1(wlVar3.d, wlVar3.e, q53.i.getInterpolation((f2 - 0.3f) / 0.7f));
            float S13 = gl.S1(wlVar3.f, wlVar3.g, interpolation);
            if (!xlVar.f) {
                float height = xlVar.b.height() * 0.8f;
                if (S12 > height) {
                    f = 1.0f - Utilities.i((S12 - height) / gl.M(16.0f), 1.0f, 0.0f);
                    float f3 = (S13 / 2.0f) * f;
                    canvas.save();
                    if (wlVar3.j) {
                        canvas.scale(-1.0f, 1.0f, S1, S12);
                    }
                    canvas.rotate(wlVar3.k, S1, S12);
                    vlVar.setAlpha((int) (Utilities.i(wlVar3.h / 0.2f, 1.0f, 0.0f) * f * 255.0f));
                    vlVar.setBounds((int) (S1 - f3), (int) (S12 - f3), (int) (S1 + f3), (int) (S12 + f3));
                    vlVar.draw(canvas);
                    vlVar.setAlpha(or7.d4);
                    canvas.restore();
                    if (((wl) arrayList.get(i2)).h < 1.0f) {
                        arrayList.remove(i2);
                        i2--;
                    }
                    i2++;
                }
            }
            f = 1.0f;
            float f32 = (S13 / 2.0f) * f;
            canvas.save();
            if (wlVar3.j) {
            }
            canvas.rotate(wlVar3.k, S1, S12);
            vlVar.setAlpha((int) (Utilities.i(wlVar3.h / 0.2f, 1.0f, 0.0f) * f * 255.0f));
            vlVar.setBounds((int) (S1 - f32), (int) (S12 - f32), (int) (S1 + f32), (int) (S12 + f32));
            vlVar.draw(canvas);
            vlVar.setAlpha(or7.d4);
            canvas.restore();
            if (((wl) arrayList.get(i2)).h < 1.0f) {
            }
            i2++;
        }
        canvas.restore();
        View view = this.d;
        if (view != null) {
            view.invalidate();
        }
        this.g = false;
    }

    public final boolean c() {
        return System.currentTimeMillis() - this.e > 2500;
    }

    public final void d(View view) {
        this.a.o(view);
        ImageReceiver imageReceiver = this.j;
        if (imageReceiver != null) {
            imageReceiver.K();
            imageReceiver.f();
        }
    }

    public final void e(int i, int i2, int i3, int i4) {
        Rect rect = this.b;
        rect.set(i, i2, i3, i4);
        ImageReceiver imageReceiver = this.j;
        if (imageReceiver != null) {
            imageReceiver.j0(rect);
        }
    }

    public final void f(View view) {
        boolean z;
        boolean z2;
        TLRPC.TL_availableReaction tL_availableReaction;
        TLRPC.Document document;
        boolean z3 = this.f;
        int i = this.h;
        vl vlVar = this.a;
        vlVar.b(view);
        this.d = view;
        ImageReceiver imageReceiver = this.j;
        if (imageReceiver == null || !this.i) {
            return;
        }
        imageReceiver.I();
        TLRPC.Document document2 = vlVar.e;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        String V = z77.V(document2, null, null);
        if (V == null || (tL_availableReaction = (TLRPC.TL_availableReaction) nv6.d0(i).r.get(V)) == null || (document = tL_availableReaction.around_animation) == null) {
            z = true;
            z2 = false;
        } else {
            if (z3) {
                StringBuilder sb = new StringBuilder();
                int i2 = m;
                m = i2 + 1;
                imageReceiver.w1 = nm9.k(sb, i2, " ");
                int f = dx3.f();
                TLRPC.Document document3 = tL_availableReaction.around_animation;
                z = true;
                imageReceiver.d0(iq5.b(tL_availableReaction.around_animation), f + "_" + f + "_pcache_compress", null, null, document3, 0);
            } else {
                iq5 b = iq5.b(document);
                String a = k99.a();
                TLRPC.Document document4 = tL_availableReaction.around_animation;
                z = true;
                imageReceiver.d0(b, a, null, null, document4, 0);
            }
            z2 = z;
        }
        if (!z2) {
            String str = dgc.h(i).e0;
            if (str != null && (tL_messages_stickerSet = nv6.d0(i).q0(str)) == null) {
                tL_messages_stickerSet = nv6.d0(i).o0(str);
            }
            if (tL_messages_stickerSet != null) {
                int i3 = this.k;
                if (i3 < 0) {
                    i3 = Math.abs(((int) Utilities.c.nextLong()) % tL_messages_stickerSet.documents.size());
                    this.k = i3;
                }
                if (z3) {
                    StringBuilder sb2 = new StringBuilder();
                    int i4 = m;
                    m = i4 + 1;
                    imageReceiver.w1 = nm9.k(sb2, i4, " ");
                    int f2 = dx3.f();
                    imageReceiver.d0(iq5.b(tL_messages_stickerSet.documents.get(this.k)), f2 + "_" + f2 + "_pcache_compress", null, null, tL_messages_stickerSet.documents.get(this.k), 0);
                } else {
                    imageReceiver.d0(iq5.b(tL_messages_stickerSet.documents.get(i3)), "60_60", null, null, tL_messages_stickerSet.documents.get(this.k), 0);
                }
                z2 = z;
            }
        }
        if (!z2) {
            imageReceiver.g0(new t69(R.raw.custom_emoji_reaction, gl.M(60.0f), gl.M(60.0f), false, null));
            return;
        }
        if (imageReceiver.y() != null) {
            imageReceiver.y().I(0, false, z);
        }
        imageReceiver.M(0);
    }
}
