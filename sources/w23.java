// default package

import android.os.Bundle;
import android.os.ResultReceiver;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class w23 {
    public static g13 a(String str, String str2) {
        return xt5.a(str, "CREATE_CANCELED") ? new e13(str2) : xt5.a(str, "CREATE_INTERRUPTED") ? new i13(str2) : new f13(str2, (byte) 2);
    }

    public static qw4 b(String str, String str2) {
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1567968963) {
                if (hashCode != -154594663) {
                    if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                        return new qp7(str2);
                    }
                } else if (str.equals("GET_INTERRUPTED")) {
                    return new rw4(str2);
                }
            } else if (str.equals("GET_CANCELED_TAG")) {
                return new nw4(str2);
            }
        }
        return new pw4(str2, (byte) 2);
    }

    public static void c(ResultReceiver resultReceiver, String str, String str2) {
        resultReceiver.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("FAILURE_RESPONSE", true);
        bundle.putString("EXCEPTION_TYPE", str);
        bundle.putString("EXCEPTION_MESSAGE", str2);
        resultReceiver.send(ConnectionsManager.DEFAULT_DATACENTER_ID, bundle);
    }
}
