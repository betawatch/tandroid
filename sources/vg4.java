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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class vg4 extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new vg4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        boolean z2;
        TLRPC.Document document;
        TLRPC.Photo photo;
        boolean z3;
        oz5 oz5Var;
        int i;
        zg4 zg4Var = (zg4) view;
        zg4Var.Q = z;
        Bitmap bitmap = null;
        zg4Var.setHost(ceeVar instanceof xg4 ? (xg4) ceeVar : null);
        zg4Var.setScrimHidden(false);
        zg4Var.setAlpha(1.0f);
        zg4Var.setCollapse(0.0f);
        z08 z08Var = (z08) lceVar.H;
        yg4 yg4Var = (yg4) lceVar.I;
        ImageReceiver imageReceiver = zg4Var.b;
        boolean z4 = zg4Var.M == z08Var;
        zg4Var.M = z08Var;
        zg4Var.N = yg4Var;
        if (!z4) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = z08Var.b;
            je0 je0Var = new je0((krd) null);
            je0Var.j(z08Var.a, z08Var.c, null, null);
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            TLRPC.PhotoSize y = photo2 != null ? hk4.y(photo2.sizes, an.M(48.0f), true, null, true) : null;
            if (y != null) {
                TLRPC.PhotoSize y2 = hk4.y(tL_sponsoredMessage.photo.sizes, 40, false, null, false);
                z2 = true;
                imageReceiver.Y(oz5.i(y, tL_sponsoredMessage.photo), "48_48", (y2 == null || y2 == y) ? null : oz5.i(y2, tL_sponsoredMessage.photo), "48_48_b", je0Var, 0L, null, tL_sponsoredMessage, 0);
            } else {
                z2 = true;
                imageReceiver.f0(je0Var);
            }
            TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
            ImageReceiver imageReceiver2 = zg4Var.c;
            if (messageMedia != null) {
                photo = messageMedia.photo;
                document = messageMedia.document;
            } else {
                document = null;
                photo = null;
            }
            ArrayList<TLRPC.PhotoSize> arrayList = photo != null ? photo.sizes : document != null ? document.thumbs : null;
            TLRPC.PhotoSize y3 = arrayList != null ? hk4.y(arrayList, an.b1(false), false, null, false) : null;
            if (y3 == null || (y3 instanceof TLRPC.TL_photoStrippedSize)) {
                imageReceiver2.f0(null);
                z3 = false;
            } else {
                int i2 = y3.w;
                int i3 = y3.h;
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
                zg4Var.O = (i2 <= 0 || i3 <= 0) ? 1.5f : i2 / i3;
                BitmapDrawable i6 = nz5.i(arrayList);
                TLRPC.PhotoSize y4 = hk4.y(arrayList, 40, false, null, false);
                oz5 i7 = photo != null ? oz5.i(y3, photo) : oz5.c(y3, document);
                if (y4 == null || y4 == y3) {
                    oz5Var = null;
                } else {
                    oz5Var = photo != null ? oz5.i(y4, photo) : oz5.c(y4, document);
                }
                imageReceiver2.Y(i7, null, oz5Var, "b", i6, 0L, null, tL_sponsoredMessage, 0);
                z3 = z2;
                bitmap = null;
            }
            zg4Var.P = z3;
            zg4Var.U = bitmap;
        }
        zg4Var.e.setTypeface(yg4Var.d ? an.o() : Typeface.DEFAULT);
        z08Var.getClass();
        zg4Var.d0 = new CharSequence[0];
        zg4Var.setContentDescription(yg4Var.c + ", " + z08Var.c + ", " + z08Var.d);
        zg4Var.p();
        zg4Var.requestLayout();
        zg4Var.invalidate();
    }

    @Override // kce
    public final boolean c(lce lceVar, lce lceVar2) {
        return lceVar.H == lceVar2.H && Objects.equals(lceVar.I, lceVar2.I) && lceVar.j == lceVar2.j;
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new zg4(context, krdVar);
    }

    @Override // kce
    public final boolean e(lce lceVar, lce lceVar2) {
        return lceVar.d == lceVar2.d;
    }
}
