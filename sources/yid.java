// default package

import android.graphics.Bitmap;
import android.media.AudioRecordingConfiguration;
import java.io.InputStream;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class yid implements um0, ljd, we {
    public final /* synthetic */ byte a;

    public /* synthetic */ yid(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ AudioRecordingConfiguration c(Object obj) {
        return (AudioRecordingConfiguration) obj;
    }

    public static /* synthetic */ void d(String str) {
        throw new UnsupportedOperationException(str);
    }

    @Override // um0
    public final Object a(Bitmap bitmap) {
        int i = 0;
        switch (this.a) {
            case 0:
                if (bitmap != null && !bitmap.isRecycled()) {
                    int height = bitmap.getHeight();
                    i = Utilities.averageBitmapColor(bitmap, 0, (height * 9) / 10, bitmap.getWidth(), height);
                    break;
                }
                break;
            default:
                if (bitmap != null && !bitmap.isRecycled()) {
                    i = Utilities.averageBitmapColor(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight() / 10);
                    break;
                }
                break;
        }
        return Integer.valueOf(i);
    }

    @Override // ljd
    public final InputStream b() {
        return a.b.getResources().openRawResource(R.raw.default_pattern);
    }

    @Override // we
    public final void y(ef efVar, int i) {
        efVar.dismiss();
    }
}
