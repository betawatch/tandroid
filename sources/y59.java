// default package

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y59 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;

    public /* synthetic */ y59(TLRPC.User user, byte b) {
        this.a = b;
        this.b = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                an.g("@" + nee.p(user));
                break;
            case 1:
                z19.c1(new ArrayList(Arrays.asList(user)));
                break;
            case 2:
                z19.c1(new ArrayList(Arrays.asList(user)));
                break;
            default:
                z19.c1(new ArrayList(Arrays.asList(user)));
                break;
        }
    }
}
