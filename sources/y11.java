// default package

import java.util.Arrays;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class y11 extends z11 {
    public static final List c = Arrays.asList(new y11(2), new y11(3), new y11(4), new y11(1), new y11(0));
    public final /* synthetic */ byte b;

    public /* synthetic */ y11(byte b) {
        this.b = b;
    }

    public static y11 o(int i) {
        List list = c;
        if (i >= 0 && i <= list.size()) {
            return (y11) list.get(i);
        }
        ka5.j("Shape type must be in range from 0 to ", list.size() - 1, ", but got ", i);
        return null;
    }

    @Override // z11
    public final float a() {
        return 1.0f;
    }

    @Override // z11
    public final int d() {
        switch (this.b) {
            case 0:
                return R.drawable.photo_arrowshape;
            case 1:
                return R.drawable.msg_msgbubble;
            case 2:
                return R.drawable.photo_circle;
            case 3:
                return R.drawable.photo_rectangle;
            default:
                return R.drawable.photo_star;
        }
    }

    @Override // z11
    public final String h(int i) {
        if (i == 0 || i == 1) {
            return "shape";
        }
        if (i != 2) {
            return null;
        }
        return "brush";
    }

    public final int l() {
        switch (this.b) {
            case 0:
                return R.drawable.photo_arrowshape;
            case 1:
                return R.drawable.msg_msgbubble2;
            case 2:
                return R.drawable.photo_circle_fill;
            case 3:
                return R.drawable.photo_rectangle_fill;
            default:
                return R.drawable.photo_star_fill;
        }
    }

    public final String m() {
        switch (this.b) {
            case 0:
                return fg6.M0(2131747351, null);
            case 1:
                return fg6.M0(2131747349, null);
            case 2:
                return fg6.M0(2131747348, null);
            case 3:
                return fg6.M0(2131747337, null);
            default:
                return fg6.M0(2131747336, null);
        }
    }

    public final int n() {
        switch (this.b) {
            case 0:
                return 4;
            case 1:
                return 3;
            case 2:
                return 0;
            case 3:
                return 1;
            default:
                return 2;
        }
    }
}
