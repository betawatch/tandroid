// default package

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class y6a {
    public final ImageReceiver a;
    public int b;
    public StaticLayout c;
    public final TextPaint d;
    public x7a e;
    public final /* synthetic */ z6a f;

    public y6a(z6a z6aVar) {
        this.f = z6aVar;
        ImageReceiver imageReceiver = new ImageReceiver(z6aVar);
        this.a = imageReceiver;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        imageReceiver.A1 = true;
        imageReceiver.q0(hl.M(6.0f));
        textPaint.setColor(-1);
        textPaint.setTextSize(hl.M(13.0f));
    }

    public final void a(int i) {
        z6a z6aVar = this.f;
        ArrayList arrayList = z6aVar.F;
        if (i < 0 || i >= arrayList.size()) {
            return;
        }
        this.e = (x7a) arrayList.get(i);
        boolean z = z6aVar.w;
        ImageReceiver imageReceiver = this.a;
        if (z) {
            imageReceiver.I();
        }
        x7a x7aVar = this.e;
        TL_stories.StoryItem storyItem = x7aVar.a;
        if (storyItem != null) {
            pab.x(imageReceiver, storyItem);
        } else {
            y9b y9bVar = x7aVar.b;
            g35[] g35VarArr = pab.a;
            if (y9bVar.c.K) {
                imageReceiver.Z(mp5.g(y9bVar.f), "320_180", null, null, null, 0L, null, null, 0);
            } else {
                imageReceiver.Z(mp5.g(y9bVar.e), "320_180", null, null, null, 0L, null, null, 0);
            }
        }
        b();
    }

    public final void b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_stories.StoryItem storyItem = this.e.a;
        if (storyItem != null) {
            z6a.a(spannableStringBuilder, storyItem.views, false);
        }
        if (spannableStringBuilder.length() == 0) {
            this.c = null;
            return;
        }
        z6a z6aVar = this.f;
        int i = (int) (z6aVar.K + 1.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextPaint textPaint = this.d;
        StaticLayout c = i4b.c(spannableStringBuilder, textPaint, i, alignment, 0.0f, null, ConnectionsManager.DEFAULT_DATACENTER_ID, 1, true);
        this.c = c;
        if (c.getLineCount() > 1) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("");
            z6a.a(spannableStringBuilder2, this.e.a.views, true);
            this.c = i4b.c(spannableStringBuilder2, textPaint, (int) (z6aVar.K + 1.0f), alignment, 0.0f, null, ConnectionsManager.DEFAULT_DATACENTER_ID, 2, true);
        }
    }
}
