// default package

import android.graphics.drawable.Drawable;
import android.util.Pair;
import android.view.View;
import java.util.Comparator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xo7 implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ xo7(byte b) {
        this.a = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return Integer.compare(((View) obj).getTop(), ((View) obj2).getTop());
            case 1:
                long j = wec.h(((Integer) obj).intValue()).Z;
                long j2 = wec.h(((Integer) obj2).intValue()).Z;
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 2:
                return ((TL_account.TL_businessWeeklyOpen) obj).start_minute - ((TL_account.TL_businessWeeklyOpen) obj2).start_minute;
            case 3:
                return ((Integer) obj2).intValue() - ((Integer) obj).intValue();
            case 4:
                int g1 = g48.g1((String) obj);
                int g12 = g48.g1((String) obj2);
                if (g1 < g12) {
                    return -1;
                }
                return g1 > g12 ? 1 : 0;
            case 5:
                int g13 = g48.g1((String) obj);
                int g14 = g48.g1((String) obj2);
                if (g13 < g14) {
                    return -1;
                }
                return g13 > g14 ? 1 : 0;
            case 6:
                Drawable[] drawableArr = PhotoViewer.e9;
                return ((a77) obj).e1() - ((a77) obj2).e1();
            case 7:
                float f = ((dm8) obj).a;
                float f2 = ((dm8) obj2).a;
                if (f > f2) {
                    return -1;
                }
                return f < f2 ? 1 : 0;
            case 8:
                return (int) ((((pp8) obj).a * 100.0f) - (((pp8) obj2).a * 100.0f));
            case 9:
                return (int) (((View) obj).getY() - ((View) obj2).getY());
            case 10:
                int i = obj instanceof tv8 ? ((tv8) obj).g : obj instanceof re7 ? ((re7) obj).d : 0;
                int i2 = obj2 instanceof tv8 ? ((tv8) obj2).g : obj2 instanceof re7 ? ((re7) obj2).d : 0;
                if (i < i2) {
                    return -1;
                }
                return i > i2 ? 1 : 0;
            case 11:
                int i3 = ProfileStoriesView.t0;
                return (int) (((xy8) obj2).i - ((xy8) obj).i);
            case 12:
                return Long.compare(((pia) obj).b, ((pia) obj2).b);
            case 13:
                return ((o49) obj).c - ((o49) obj2).c;
            case 14:
                return (int) (l89.j((TLObject) obj) - l89.j((TLObject) obj2));
            case 15:
                return Float.compare(((na9) obj).a, ((na9) obj2).a);
            case 16:
                return ((pn9) obj).d - ((pn9) obj2).d;
            case 17:
                return ((dx9) obj2).c() - ((dx9) obj).c();
            case 18:
                return ((dx9) obj).k - ((dx9) obj2).k;
            case 19:
                return ((dx9) obj2).c() - ((dx9) obj).c();
            case 20:
                int i4 = ((hz9) obj).b;
                int i5 = ((hz9) obj2).b;
                if (i4 < i5) {
                    return 1;
                }
                return i4 > i5 ? -1 : 0;
            case 21:
                return hl.A(((TLRPC.Message) obj).seq_out, ((TLRPC.Message) obj2).seq_out);
            case 22:
                int i6 = ((n1a) obj).b.out_seq_no;
                int i7 = ((n1a) obj2).b.out_seq_no;
                if (i6 > i7) {
                    return 1;
                }
                return i6 < i7 ? -1 : 0;
            case 23:
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                if (((Float) pair.first).floatValue() > ((Float) pair2.first).floatValue()) {
                    return 1;
                }
                return ((Float) pair2.first).floatValue() > ((Float) pair.first).floatValue() ? -1 : 0;
            case 24:
                Pair pair3 = (Pair) obj;
                Pair pair4 = (Pair) obj2;
                if (((Float) pair3.first).floatValue() > ((Float) pair4.first).floatValue()) {
                    return 1;
                }
                return ((Float) pair4.first).floatValue() > ((Float) pair3.first).floatValue() ? -1 : 0;
            case 25:
                return ((h80) ((nz2) obj)).a.compareTo(((h80) ((nz2) obj2)).a);
            case 26:
                long j3 = wec.h(((Integer) obj).intValue()).Z;
                long j4 = wec.h(((Integer) obj2).intValue()).Z;
                if (j3 > j4) {
                    return 1;
                }
                return j3 < j4 ? -1 : 0;
            case 27:
                int i8 = ((sha) obj).c;
                int i9 = ((sha) obj2).c;
                if (i8 < i9) {
                    return 1;
                }
                return i8 > i9 ? -1 : 0;
            case 28:
                pia piaVar = (pia) obj;
                pia piaVar2 = (pia) obj2;
                pia piaVar3 = qia.x1;
                long j5 = piaVar3 == piaVar ? -200000L : 0L;
                if (!piaVar.d) {
                    j5 += 100000;
                }
                long j6 = piaVar3 == piaVar2 ? -200000L : 0L;
                if (!piaVar2.d) {
                    j6 += 100000;
                }
                return Long.compare(piaVar.b + j5, piaVar2.b + j6);
            default:
                return ((yla) obj2).c - ((yla) obj).c;
        }
    }

    public /* synthetic */ xo7(Object obj, byte b) {
        this.a = b;
    }
}
