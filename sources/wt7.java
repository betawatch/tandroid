// default package

import android.graphics.drawable.Drawable;
import android.util.Pair;
import java.util.Comparator;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wt7 implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ wt7(byte b) {
        this.a = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                long j = znc.h(((Integer) obj).intValue()).Z;
                long j2 = znc.h(((Integer) obj2).intValue()).Z;
                if (j <= j2) {
                    if (j < j2) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                int i1 = jb8.i1((String) obj);
                int i12 = jb8.i1((String) obj2);
                if (i1 >= i12) {
                    if (i1 > i12) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 6:
                int i13 = jb8.i1((String) obj);
                int i14 = jb8.i1((String) obj2);
                if (i13 >= i14) {
                    if (i13 > i14) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 7:
                Drawable[] drawableArr = PhotoViewer.f9;
                break;
            case 8:
                float f = ((ft8) obj).a;
                float f2 = ((ft8) obj2).a;
                if (f <= f2) {
                    if (f < f2) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                int i = obj instanceof x29 ? ((x29) obj).g : obj instanceof ck7 ? ((ck7) obj).d : 0;
                int i2 = obj2 instanceof x29 ? ((x29) obj2).g : obj2 instanceof ck7 ? ((ck7) obj2).d : 0;
                if (i >= i2) {
                    if (i > i2) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 12:
                z39 z39Var = (z39) obj;
                z39 z39Var2 = (z39) obj2;
                boolean z = z39Var.N;
                if (z == z39Var2.N) {
                    break;
                } else if (z) {
                    break;
                }
                break;
            case 13:
                break;
            case 14:
                break;
            case 15:
                int i3 = ProfileStoriesView.t0;
                break;
            case 16:
                break;
            case 17:
                break;
            case 18:
                break;
            case 19:
                break;
            case 20:
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) obj2;
                boolean z2 = starGift.is_new;
                if (z2 == starGift2.is_new) {
                    break;
                } else if (!z2) {
                    break;
                }
                break;
            case 21:
                break;
            case 22:
                break;
            case 23:
                break;
            case 24:
                break;
            case 25:
                int i4 = ((k6a) obj).b;
                int i5 = ((k6a) obj2).b;
                if (i4 >= i5) {
                    if (i4 > i5) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 26:
                break;
            case 27:
                int i6 = ((p8a) obj).b.out_seq_no;
                int i7 = ((p8a) obj2).b.out_seq_no;
                if (i6 <= i7) {
                    if (i6 < i7) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 28:
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                if (((Float) pair.first).floatValue() <= ((Float) pair2.first).floatValue()) {
                    if (((Float) pair2.first).floatValue() > ((Float) pair.first).floatValue()) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            default:
                Pair pair3 = (Pair) obj;
                Pair pair4 = (Pair) obj2;
                if (((Float) pair3.first).floatValue() <= ((Float) pair4.first).floatValue()) {
                    if (((Float) pair4.first).floatValue() > ((Float) pair3.first).floatValue()) {
                        break;
                    }
                } else {
                    break;
                }
                break;
        }
        return -1;
    }

    public /* synthetic */ wt7(Object obj, byte b) {
        this.a = b;
    }
}
