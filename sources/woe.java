// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class woe {
    public static void a(qnc qncVar, long j, long j2) {
        String str;
        if (qncVar == null || (qncVar instanceof ync) || (qncVar instanceof snc) || (qncVar instanceof xnc) || (str = qncVar.type) == null || str.isEmpty()) {
            return;
        }
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = new TLRPC.TL_fileLocationToBeDeprecated();
        if (j != 0) {
            tL_fileLocationToBeDeprecated.volume_id = -j;
            tL_fileLocationToBeDeprecated.local_id = qncVar.type.charAt(0);
        } else {
            if (j2 == 0) {
                return;
            }
            tL_fileLocationToBeDeprecated.volume_id = -j2;
            tL_fileLocationToBeDeprecated.local_id = qncVar.type.charAt(0) + 1000;
        }
        qncVar.location = tL_fileLocationToBeDeprecated;
    }
}
