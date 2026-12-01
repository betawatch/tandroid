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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yp7 implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ yp7(byte b) {
        this.a = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return Integer.compare(((View) obj).getTop(), ((View) obj2).getTop());
            case 1:
                long j = bgc.h(((Integer) obj).intValue()).Z;
                long j2 = bgc.h(((Integer) obj2).intValue()).Z;
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 2:
                return ((TL_account.TL_businessWeeklyOpen) obj).start_minute - ((TL_account.TL_businessWeeklyOpen) obj2).start_minute;
            case 3:
                return ((Integer) obj2).intValue() - ((Integer) obj).intValue();
            case 4:
                int g1 = j58.g1((String) obj);
                int g12 = j58.g1((String) obj2);
                if (g1 < g12) {
                    return -1;
                }
                return g1 > g12 ? 1 : 0;
            case 5:
                int g13 = j58.g1((String) obj);
                int g14 = j58.g1((String) obj2);
                if (g13 < g14) {
                    return -1;
                }
                return g13 > g14 ? 1 : 0;
            case 6:
                Drawable[] drawableArr = PhotoViewer.e9;
                return ((a87) obj).e1() - ((a87) obj2).e1();
            case 7:
                float f = ((in8) obj).a;
                float f2 = ((in8) obj2).a;
                if (f > f2) {
                    return -1;
                }
                return f < f2 ? 1 : 0;
            case 8:
                return (int) ((((tq8) obj).a * 100.0f) - (((tq8) obj2).a * 100.0f));
            case 9:
                return (int) (((View) obj).getY() - ((View) obj2).getY());
            case 10:
                int i = obj instanceof ww8 ? ((ww8) obj).g : obj instanceof sf7 ? ((sf7) obj).d : 0;
                int i2 = obj2 instanceof ww8 ? ((ww8) obj2).g : obj2 instanceof sf7 ? ((sf7) obj2).d : 0;
                if (i < i2) {
                    return -1;
                }
                return i > i2 ? 1 : 0;
            case 11:
                int i3 = ProfileStoriesView.t0;
                return (int) (((a09) obj2).i - ((a09) obj).i);
            case 12:
                return Long.compare(((uja) obj).b, ((uja) obj2).b);
            case 13:
                return ((q59) obj).c - ((q59) obj2).c;
            case 14:
                return (int) (n99.j((TLObject) obj) - n99.j((TLObject) obj2));
            case 15:
                return Float.compare(((pb9) obj).a, ((pb9) obj2).a);
            case 16:
                return ((so9) obj).d - ((so9) obj2).d;
            case 17:
                return ((fy9) obj2).c() - ((fy9) obj).c();
            case 18:
                return ((fy9) obj).k - ((fy9) obj2).k;
            case 19:
                return ((fy9) obj2).c() - ((fy9) obj).c();
            case 20:
                int i4 = ((j0a) obj).b;
                int i5 = ((j0a) obj2).b;
                if (i4 < i5) {
                    return 1;
                }
                return i4 > i5 ? -1 : 0;
            case 21:
                return gl.A(((TLRPC.Message) obj).seq_out, ((TLRPC.Message) obj2).seq_out);
            case 22:
                int i6 = ((p2a) obj).b.out_seq_no;
                int i7 = ((p2a) obj2).b.out_seq_no;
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
                return ((r80) ((g03) obj)).a.compareTo(((r80) ((g03) obj2)).a);
            case 26:
                long j3 = bgc.h(((Integer) obj).intValue()).Z;
                long j4 = bgc.h(((Integer) obj2).intValue()).Z;
                if (j3 > j4) {
                    return 1;
                }
                return j3 < j4 ? -1 : 0;
            case 27:
                int i8 = ((xia) obj).c;
                int i9 = ((xia) obj2).c;
                if (i8 < i9) {
                    return 1;
                }
                return i8 > i9 ? -1 : 0;
            case 28:
                uja ujaVar = (uja) obj;
                uja ujaVar2 = (uja) obj2;
                uja ujaVar3 = vja.x1;
                long j5 = ujaVar3 == ujaVar ? -200000L : 0L;
                if (!ujaVar.d) {
                    j5 += 100000;
                }
                long j6 = ujaVar3 == ujaVar2 ? -200000L : 0L;
                if (!ujaVar2.d) {
                    j6 += 100000;
                }
                return Long.compare(ujaVar.b + j5, ujaVar2.b + j6);
            default:
                return ((ena) obj2).c - ((ena) obj).c;
        }
    }

    public /* synthetic */ yp7(Object obj, byte b) {
        this.a = b;
    }
}
