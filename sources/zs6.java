// default package

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public interface zs6 {
    void e(int i, b73 b73Var, long j, int i2);

    void flush();

    ByteBuffer getInputBuffer(int i);

    ByteBuffer getOutputBuffer(int i);

    MediaFormat getOutputFormat();

    void j(int i, int i2, int i3, long j);

    void k(int i);

    void l();

    void m(int i, long j);

    int n();

    int o(MediaCodec.BufferInfo bufferInfo);

    boolean p(t64 t64Var);

    void q(j1c j1cVar);

    void r(int i);

    void release();

    void s(Surface surface);

    void setParameters(Bundle bundle);

    void t(ArrayList arrayList);

    void u(qt6 qt6Var, Handler handler);

    void v(ArrayList arrayList);
}
