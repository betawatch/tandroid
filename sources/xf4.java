// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xf4 extends hi0 {
    public final ArrayList d;
    public final Bitmap e;
    public final boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x01dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public xf4(int i, f6c f6cVar, Context context) {
        super(context, f6cVar);
        SparseIntArray sparseIntArray;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.f = i;
        ArrayList arrayList2 = new ArrayList();
        ep7 s1 = ep7.s1(ztc.w0);
        if (i == 0) {
            arrayList2.add(new vf4(R.drawable.msg_stories_order, 20, on6.M0(2131746547, null), on6.M0(2131746546, null)));
            arrayList2.add(new vf4(R.drawable.msg_stories_stealth, 15, on6.M0(2131746541, null), on6.M0(2131746540, null)));
            arrayList2.add(new vf4(R.drawable.menu_quality_hd, 25, on6.M0(2131746545, null), on6.M0(2131746544, null)));
            arrayList2.add(new vf4(R.drawable.msg_stories_views, 16, on6.M0(2131746539, null), on6.M0(2131746538, null)));
            arrayList2.add(new vf4(R.drawable.msg_stories_timer, 17, on6.M0(2131746551, null), on6.M0(2131746550, null)));
            arrayList2.add(new vf4(R.drawable.msg_stories_save, 18, on6.M0(2131746543, null), on6.M0(2131746542, null)));
            arrayList2.add(new vf4(R.drawable.msg_stories_caption, 21, on6.M0(2131746553, null), on6.M0(2131746552, null)));
            arrayList2.add(new vf4(R.drawable.msg_stories_link, 19, on6.M0(2131746549, null), on6.M0(2131746548, null)));
        } else if (i == 1) {
            sparseIntArray = s1.K0;
            arrayList2.add(new vf4(R.drawable.menu_premium_location, 29, on6.M0(2131746661, null), on6.M0(2131746660, null)));
            arrayList2.add(new vf4(R.drawable.menu_premium_clock, 30, on6.M0(2131746659, null), on6.M0(2131746658, null)));
            arrayList2.add(new vf4(R.drawable.menu_quickreply, 31, on6.M0(2131746657, null), on6.M0(2131746656, null)));
            arrayList2.add(new vf4(R.drawable.menu_feature_status, 32, on6.M0(2131746665, null), on6.M0(2131746664, null)));
            arrayList2.add(new vf4(R.drawable.menu_premium_away, 33, on6.M0(2131746672, null), on6.M0(2131746671, null)));
            arrayList2.add(new vf4(R.drawable.menu_premium_chatbot, 34, on6.M0(2131746667, null), on6.M0(2131746666, null)));
            arrayList2.add(new vf4(R.drawable.menu_feature_intro, 36, on6.M0(2131746663, null), on6.M0(2131746662, null)));
            arrayList2.add(new vf4(R.drawable.menu_premium_chatlink, 37, on6.M0(2131746670, null), on6.M0(2131746669, null)));
            if (sparseIntArray != null) {
                Collections.sort(arrayList2, new i11(sparseIntArray, (byte) 5));
            }
            arrayList.add(new vf4(0));
            arrayList.addAll(arrayList2);
            arrayList.add(new vf4(2));
            Bitmap createBitmap = Bitmap.createBitmap(arrayList.size(), 1, Bitmap.Config.ARGB_8888);
            this.e = createBitmap;
            Canvas canvas = new Canvas(createBitmap);
            Paint paint = new Paint();
            paint.setShader(new LinearGradient(0.0f, 0.0f, createBitmap.getWidth(), 0.0f, new int[]{j6c.v0(null, j6c.uk, false), j6c.v0(null, j6c.vk, false), j6c.v0(null, j6c.wk, false), j6c.v0(null, j6c.xk, false)}, (float[]) null, Shader.TileMode.CLAMP));
            canvas.drawRect(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight(), paint);
        }
        sparseIntArray = null;
        if (sparseIntArray != null) {
        }
        arrayList.add(new vf4(0));
        arrayList.addAll(arrayList2);
        arrayList.add(new vf4(2));
        Bitmap createBitmap2 = Bitmap.createBitmap(arrayList.size(), 1, Bitmap.Config.ARGB_8888);
        this.e = createBitmap2;
        Canvas canvas2 = new Canvas(createBitmap2);
        Paint paint2 = new Paint();
        paint2.setShader(new LinearGradient(0.0f, 0.0f, createBitmap2.getWidth(), 0.0f, new int[]{j6c.v0(null, j6c.uk, false), j6c.v0(null, j6c.vk, false), j6c.v0(null, j6c.wk, false), j6c.v0(null, j6c.xk, false)}, (float[]) null, Shader.TileMode.CLAMP));
        canvas2.drawRect(0.0f, 0.0f, createBitmap2.getWidth(), createBitmap2.getHeight(), paint2);
    }
}
