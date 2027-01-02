// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class yoe {
    public static void a(b0d b0dVar) {
        if (b0dVar.id != 0) {
            int size = b0dVar.thumbs.size();
            for (int i = 0; i < size; i++) {
                qnc qncVar = b0dVar.thumbs.get(i);
                if ((qncVar.location instanceof TLRPC.TL_fileLocationUnavailable) && !TextUtils.isEmpty(qncVar.type)) {
                    TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = new TLRPC.TL_fileLocationToBeDeprecated();
                    qncVar.location = tL_fileLocationToBeDeprecated;
                    tL_fileLocationToBeDeprecated.volume_id = -b0dVar.id;
                    tL_fileLocationToBeDeprecated.local_id = qncVar.type.charAt(0) + 2000;
                }
            }
        }
    }
}
