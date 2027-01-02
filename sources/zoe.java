// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class zoe {
    public static void a(hbd hbdVar, long j, long j2) {
        String str;
        if ((hbdVar instanceof TLRPC.TL_videoSize_layer127) || (hbdVar instanceof TLRPC.TL_videoSize_layer115) || hbdVar == null || (str = hbdVar.type) == null || str.isEmpty()) {
            return;
        }
        if (j == 0 && j2 == 0) {
            return;
        }
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = new TLRPC.TL_fileLocationToBeDeprecated();
        hbdVar.location = tL_fileLocationToBeDeprecated;
        if (j != 0) {
            tL_fileLocationToBeDeprecated.volume_id = -j;
            tL_fileLocationToBeDeprecated.local_id = hbdVar.type.charAt(0);
        } else {
            tL_fileLocationToBeDeprecated.volume_id = -j2;
            tL_fileLocationToBeDeprecated.local_id = hbdVar.type.charAt(0) + 1000;
        }
    }
}
