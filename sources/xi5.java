// default package

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class xi5 extends kfc {
    public final int Q;
    public final ArrayList R;
    public boolean S;
    public kbb T;
    public boolean U;
    public boolean V;
    public int W;
    public int X;
    public boolean Y;
    public int Z;
    public String a0;
    public String b0;
    public int c0;
    public da5 d0;
    public final boolean[] e0;

    public xi5(lc9 lc9Var, Activity activity, int i) {
        super(lc9Var, activity, i, 0, false, null, null);
        this.R = new ArrayList();
        this.W = 0;
        this.X = -1;
        this.e0 = new boolean[1];
        this.w = new yw4((Object) this, (byte) 12);
        this.Q = i;
    }

    public static String Y(String str, boolean[] zArr) {
        if (zArr != null) {
            zArr[0] = false;
        }
        if (str == null || str.isEmpty()) {
            return null;
        }
        String trim = str.trim();
        if (trim.length() <= 1) {
            return null;
        }
        if ((trim.charAt(0) != '#' && trim.charAt(0) != '$') || trim.indexOf(64) >= 0) {
            return null;
        }
        if (zArr != null) {
            zArr[0] = trim.charAt(0) == '$';
        }
        return trim.substring(1);
    }

    public final void W() {
        kbb kbbVar = this.T;
        if (kbbVar != null && kbbVar.I != 0) {
            ConnectionsManager.getInstance(kbbVar.c).cancelRequest(kbbVar.I, true);
            kbbVar.I = 0;
        }
        this.S = false;
        if (this.X >= 0) {
            ConnectionsManager.getInstance(this.Q).cancelRequest(this.X, true);
            this.X = -1;
        }
        ol.r(this.d0);
        this.W++;
        this.V = false;
    }

    public final void X() {
        lc9 lc9Var;
        if (TextUtils.isEmpty(this.a0) || this.Y || this.V || (lc9Var = this.d) == null) {
            return;
        }
        for (int i = 0; i < lc9Var.getChildCount(); i++) {
            if (lc9Var.getChildAt(i) instanceof kn4) {
                Z(this.a0);
                return;
            }
        }
    }

    public final void Z(String str) {
        this.a0 = str;
        String Y = Y(str, this.e0);
        if (!TextUtils.equals(this.b0, Y)) {
            this.R.clear();
            this.Y = false;
            this.Z = 0;
            W();
        } else if (this.V) {
            return;
        }
        int i = this.W + 1;
        this.W = i;
        if (Y == null) {
            return;
        }
        this.V = true;
        O(true);
        da5 da5Var = new da5(this, i, Y, (byte) 2);
        this.d0 = da5Var;
        ol.e3(da5Var, 300L);
    }
}
