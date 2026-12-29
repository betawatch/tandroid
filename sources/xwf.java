// default package

import android.media.AudioRecordingConfiguration;
import java.io.InputStream;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class xwf implements ywf, re {
    public static /* bridge */ /* synthetic */ AudioRecordingConfiguration b(Object obj) {
        return (AudioRecordingConfiguration) obj;
    }

    public static /* synthetic */ void c(String str) {
        throw new UnsupportedOperationException(str);
    }

    @Override // ywf
    public final InputStream a() {
        return a.b.getResources().openRawResource(R.raw.default_pattern);
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        zeVar.dismiss();
    }
}
