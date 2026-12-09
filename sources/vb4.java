// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class vb4 extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new vb4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        boolean z2;
        TLRPC.Document document;
        TLRPC.Photo photo;
        boolean z3;
        ws5 ws5Var;
        int i;
        zb4 zb4Var = (zb4) view;
        zb4Var.N = z;
        Bitmap bitmap = null;
        zb4Var.setHost(gicVar instanceof xb4 ? (xb4) gicVar : null);
        zb4Var.setScrimHidden(false);
        zb4Var.setAlpha(1.0f);
        zb4Var.setCollapse(0.0f);
        at7 at7Var = (at7) sgcVar.H;
        yb4 yb4Var = (yb4) sgcVar.I;
        ImageReceiver imageReceiver = zb4Var.b;
        boolean z4 = zb4Var.J == at7Var;
        zb4Var.J = at7Var;
        zb4Var.K = yb4Var;
        if (!z4) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = at7Var.b;
            zc0 zc0Var = new zc0((iwb) null);
            zc0Var.j(at7Var.a, at7Var.c, null, null);
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            TLRPC.PhotoSize x = photo2 != null ? hf4.x(photo2.sizes, bm.M(48.0f), true, null, true) : null;
            if (x != null) {
                TLRPC.PhotoSize x2 = hf4.x(tL_sponsoredMessage.photo.sizes, 40, false, null, false);
                z2 = true;
                imageReceiver.Z(ws5.i(x, tL_sponsoredMessage.photo), "48_48", (x2 == null || x2 == x) ? null : ws5.i(x2, tL_sponsoredMessage.photo), "48_48_b", zc0Var, 0L, null, tL_sponsoredMessage, 0);
            } else {
                z2 = true;
                imageReceiver.g0(zc0Var);
            }
            TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
            ImageReceiver imageReceiver2 = zb4Var.c;
            if (messageMedia != null) {
                photo = messageMedia.photo;
                document = messageMedia.document;
            } else {
                document = null;
                photo = null;
            }
            ArrayList<TLRPC.PhotoSize> arrayList = photo != null ? photo.sizes : document != null ? document.thumbs : null;
            TLRPC.PhotoSize x3 = arrayList != null ? hf4.x(arrayList, bm.a1(false), false, null, false) : null;
            if (x3 == null || (x3 instanceof TLRPC.TL_photoStrippedSize)) {
                imageReceiver2.g0(null);
                z3 = false;
            } else {
                int i2 = x3.w;
                int i3 = x3.h;
                if (document != null) {
                    ArrayList<TLRPC.DocumentAttribute> arrayList2 = document.attributes;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        TLRPC.DocumentAttribute documentAttribute = arrayList2.get(i4);
                        i4++;
                        TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                        if ((documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo) || (documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize)) {
                            int i5 = documentAttribute2.w;
                            if (i5 > 0 && (i = documentAttribute2.h) > 0) {
                                i3 = i;
                                i2 = i5;
                            }
                        }
                    }
                }
                zb4Var.L = (i2 <= 0 || i3 <= 0) ? 1.5f : i2 / i3;
                BitmapDrawable i6 = vs5.i(arrayList);
                TLRPC.PhotoSize x4 = hf4.x(arrayList, 40, false, null, false);
                ws5 i7 = photo != null ? ws5.i(x3, photo) : ws5.c(x3, document);
                if (x4 == null || x4 == x3) {
                    ws5Var = null;
                } else {
                    ws5Var = photo != null ? ws5.i(x4, photo) : ws5.c(x4, document);
                }
                imageReceiver2.Z(i7, null, ws5Var, "b", i6, 0L, null, tL_sponsoredMessage, 0);
                z3 = z2;
                bitmap = null;
            }
            zb4Var.M = z3;
            zb4Var.R = bitmap;
        }
        zb4Var.e.setTypeface(yb4Var.d ? bm.o() : Typeface.DEFAULT);
        at7Var.getClass();
        zb4Var.a0 = new CharSequence[0];
        zb4Var.setContentDescription(yb4Var.c + ", " + at7Var.c + ", " + at7Var.d);
        zb4Var.p();
        zb4Var.requestLayout();
        zb4Var.invalidate();
    }

    @Override // rgc
    public final boolean c(sgc sgcVar, sgc sgcVar2) {
        return sgcVar.H == sgcVar2.H && Objects.equals(sgcVar.I, sgcVar2.I) && sgcVar.j == sgcVar2.j;
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new zb4(context, iwbVar);
    }

    @Override // rgc
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        return sgcVar.d == sgcVar2.d;
    }
}
