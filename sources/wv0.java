// default package

import android.app.DownloadManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.view.View;
import android.webkit.URLUtil;
import android.webkit.WebView;
import java.net.URLDecoder;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class wv0 implements View.OnLongClickListener {
    public final /* synthetic */ kw0 a;

    public wv0(kw0 kw0Var) {
        this.a = kw0Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        WebView.HitTestResult hitTestResult = this.a.getHitTestResult();
        final byte b = 0;
        final byte b2 = 1;
        if (hitTestResult.getType() == 7) {
            final String extra = hitTestResult.getExtra();
            ol.d3(new Runnable(this) { // from class: uv0
                public final /* synthetic */ wv0 b;

                {
                    this.b = this;
                }

                /* JADX WARN: Can't wrap try/catch for region: R(8:22|23|24|(4:28|30|31|32)|37|30|31|32) */
                /* JADX WARN: Code restructure failed: missing block: B:35:0x00ae, code lost:
                
                    r4 = e;
                 */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    String str;
                    String str2;
                    Uri parse;
                    String str3;
                    String str4;
                    byte b3 = b;
                    final String str5 = extra;
                    final wv0 wv0Var = this.b;
                    final byte b4 = 0;
                    final byte b5 = 1;
                    switch (b3) {
                        case 0:
                            kw0 kw0Var = wv0Var.a;
                            ky0 h = cn9.h(1, null, kw0Var.getContext(), false);
                            try {
                                parse = Uri.parse(str5);
                            } catch (Exception e) {
                                try {
                                    ue4.g(e, false);
                                } catch (Exception e2) {
                                    e = e2;
                                    str = str5;
                                    ue4.g(e, true);
                                    str2 = str;
                                    h.Q = true;
                                    h.O = str2;
                                    h.P = false;
                                    CharSequence[] charSequenceArr = {of6.M0(2131747506, null), of6.M0(2131747508, null), of6.M0(2131751724, null)};
                                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: vv0
                                        @Override // android.content.DialogInterface.OnClickListener
                                        public final void onClick(DialogInterface dialogInterface, int i) {
                                            byte b6 = b5;
                                            String str6 = str5;
                                            wv0 wv0Var2 = wv0Var;
                                            switch (b6) {
                                                case 0:
                                                    kw0 kw0Var2 = wv0Var2.a;
                                                    if (i != 0) {
                                                        if (i != 1) {
                                                            if (i == 2) {
                                                                ol.g(str6);
                                                                ow0 ow0Var = kw0Var2.R;
                                                                if (ow0Var != null) {
                                                                    new b41(ow0Var, ow0Var.e).k(false).k(true);
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            try {
                                                                String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                                if (guessFileName == null) {
                                                                    guessFileName = "image.png";
                                                                }
                                                                DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                                request.setMimeType("image/*");
                                                                request.setDescription(of6.M0(2131742472, null));
                                                                request.setNotificationVisibility(1);
                                                                request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                                DownloadManager downloadManager = (DownloadManager) kw0Var2.getContext().getSystemService("download");
                                                                if (downloadManager != null) {
                                                                    downloadManager.enqueue(request);
                                                                }
                                                                ow0 ow0Var2 = kw0Var2.R;
                                                                if (ow0Var2 != null) {
                                                                    new b41(ow0Var2, ow0Var2.e).Q(R.raw.ic_download, 36, ol.T2(of6.a0(null, null, 2131742471, guessFileName))).k(true);
                                                                    break;
                                                                }
                                                            } catch (Exception e3) {
                                                                ue4.g(e3, true);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent.putExtra("create_new_tab", true);
                                                            intent.putExtra("com.android.browser.application_id", kw0Var2.getContext().getPackageName());
                                                            kw0Var2.getContext().startActivity(intent);
                                                            break;
                                                        } catch (Exception e4) {
                                                            ue4.g(e4, true);
                                                            kw0Var2.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    kw0 kw0Var3 = wv0Var2.a;
                                                    if (i != 0) {
                                                        if (i != 1) {
                                                            if (i == 2) {
                                                                ol.g(str6);
                                                                ow0 ow0Var3 = kw0Var3.R;
                                                                if (ow0Var3 != null) {
                                                                    new b41(ow0Var3, ow0Var3.e).k(false).k(true);
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            try {
                                                                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                                intent2.putExtra("create_new_tab", true);
                                                                intent2.putExtra("com.android.browser.application_id", kw0Var3.getContext().getPackageName());
                                                                kw0Var3.getContext().startActivity(intent2);
                                                                break;
                                                            } catch (Exception e5) {
                                                                ue4.g(e5, true);
                                                                kw0Var3.loadUrl(str6);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        kw0Var3.loadUrl(str6);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    };
                                    h.L = charSequenceArr;
                                    h.K = onClickListener;
                                    h.show();
                                    kw0Var.G = h;
                                    return;
                                }
                            }
                            if (parse != null && !parse.getScheme().equalsIgnoreCase("data")) {
                                str = k11.x(parse, null, null, k11.a(parse.getHost()), null);
                                str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
                                h.Q = true;
                                h.O = str2;
                                h.P = false;
                                CharSequence[] charSequenceArr2 = {of6.M0(2131747506, null), of6.M0(2131747508, null), of6.M0(2131751724, null)};
                                DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: vv0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        byte b6 = b5;
                                        String str6 = str5;
                                        wv0 wv0Var2 = wv0Var;
                                        switch (b6) {
                                            case 0:
                                                kw0 kw0Var2 = wv0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            ol.g(str6);
                                                            ow0 ow0Var = kw0Var2.R;
                                                            if (ow0Var != null) {
                                                                new b41(ow0Var, ow0Var.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                            if (guessFileName == null) {
                                                                guessFileName = "image.png";
                                                            }
                                                            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                            request.setMimeType("image/*");
                                                            request.setDescription(of6.M0(2131742472, null));
                                                            request.setNotificationVisibility(1);
                                                            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                            DownloadManager downloadManager = (DownloadManager) kw0Var2.getContext().getSystemService("download");
                                                            if (downloadManager != null) {
                                                                downloadManager.enqueue(request);
                                                            }
                                                            ow0 ow0Var2 = kw0Var2.R;
                                                            if (ow0Var2 != null) {
                                                                new b41(ow0Var2, ow0Var2.e).Q(R.raw.ic_download, 36, ol.T2(of6.a0(null, null, 2131742471, guessFileName))).k(true);
                                                                break;
                                                            }
                                                        } catch (Exception e3) {
                                                            ue4.g(e3, true);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent.putExtra("create_new_tab", true);
                                                        intent.putExtra("com.android.browser.application_id", kw0Var2.getContext().getPackageName());
                                                        kw0Var2.getContext().startActivity(intent);
                                                        break;
                                                    } catch (Exception e4) {
                                                        ue4.g(e4, true);
                                                        kw0Var2.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                                break;
                                            default:
                                                kw0 kw0Var3 = wv0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            ol.g(str6);
                                                            ow0 ow0Var3 = kw0Var3.R;
                                                            if (ow0Var3 != null) {
                                                                new b41(ow0Var3, ow0Var3.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent2.putExtra("create_new_tab", true);
                                                            intent2.putExtra("com.android.browser.application_id", kw0Var3.getContext().getPackageName());
                                                            kw0Var3.getContext().startActivity(intent2);
                                                            break;
                                                        } catch (Exception e5) {
                                                            ue4.g(e5, true);
                                                            kw0Var3.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    kw0Var3.loadUrl(str6);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                h.L = charSequenceArr2;
                                h.K = onClickListener2;
                                h.show();
                                kw0Var.G = h;
                            }
                            str = str5;
                            str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
                            h.Q = true;
                            h.O = str2;
                            h.P = false;
                            CharSequence[] charSequenceArr22 = {of6.M0(2131747506, null), of6.M0(2131747508, null), of6.M0(2131751724, null)};
                            DialogInterface.OnClickListener onClickListener22 = new DialogInterface.OnClickListener() { // from class: vv0
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b6 = b5;
                                    String str6 = str5;
                                    wv0 wv0Var2 = wv0Var;
                                    switch (b6) {
                                        case 0:
                                            kw0 kw0Var2 = wv0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        ol.g(str6);
                                                        ow0 ow0Var = kw0Var2.R;
                                                        if (ow0Var != null) {
                                                            new b41(ow0Var, ow0Var.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                        if (guessFileName == null) {
                                                            guessFileName = "image.png";
                                                        }
                                                        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                        request.setMimeType("image/*");
                                                        request.setDescription(of6.M0(2131742472, null));
                                                        request.setNotificationVisibility(1);
                                                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                        DownloadManager downloadManager = (DownloadManager) kw0Var2.getContext().getSystemService("download");
                                                        if (downloadManager != null) {
                                                            downloadManager.enqueue(request);
                                                        }
                                                        ow0 ow0Var2 = kw0Var2.R;
                                                        if (ow0Var2 != null) {
                                                            new b41(ow0Var2, ow0Var2.e).Q(R.raw.ic_download, 36, ol.T2(of6.a0(null, null, 2131742471, guessFileName))).k(true);
                                                            break;
                                                        }
                                                    } catch (Exception e3) {
                                                        ue4.g(e3, true);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent.putExtra("create_new_tab", true);
                                                    intent.putExtra("com.android.browser.application_id", kw0Var2.getContext().getPackageName());
                                                    kw0Var2.getContext().startActivity(intent);
                                                    break;
                                                } catch (Exception e4) {
                                                    ue4.g(e4, true);
                                                    kw0Var2.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            kw0 kw0Var3 = wv0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        ol.g(str6);
                                                        ow0 ow0Var3 = kw0Var3.R;
                                                        if (ow0Var3 != null) {
                                                            new b41(ow0Var3, ow0Var3.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent2.putExtra("create_new_tab", true);
                                                        intent2.putExtra("com.android.browser.application_id", kw0Var3.getContext().getPackageName());
                                                        kw0Var3.getContext().startActivity(intent2);
                                                        break;
                                                    } catch (Exception e5) {
                                                        ue4.g(e5, true);
                                                        kw0Var3.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                kw0Var3.loadUrl(str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            h.L = charSequenceArr22;
                            h.K = onClickListener22;
                            h.show();
                            kw0Var.G = h;
                            break;
                        default:
                            kw0 kw0Var2 = wv0Var.a;
                            ky0 h2 = cn9.h(1, null, kw0Var2.getContext(), false);
                            try {
                                Uri parse2 = Uri.parse(str5);
                                str3 = k11.x(parse2, null, null, k11.a(parse2.getHost()), null);
                            } catch (Exception e3) {
                                try {
                                    ue4.g(e3, false);
                                    str3 = str5;
                                } catch (Exception e4) {
                                    e = e4;
                                    str3 = str5;
                                    ue4.g(e, true);
                                    str4 = str3;
                                    h2.Q = true;
                                    h2.O = str4;
                                    h2.P = false;
                                    CharSequence[] charSequenceArr3 = {of6.M0(2131747508, null), of6.M0(2131754934, null), of6.M0(2131751719, null)};
                                    DialogInterface.OnClickListener onClickListener3 = new DialogInterface.OnClickListener() { // from class: vv0
                                        @Override // android.content.DialogInterface.OnClickListener
                                        public final void onClick(DialogInterface dialogInterface, int i) {
                                            byte b6 = b4;
                                            String str6 = str5;
                                            wv0 wv0Var2 = wv0Var;
                                            switch (b6) {
                                                case 0:
                                                    kw0 kw0Var22 = wv0Var2.a;
                                                    if (i != 0) {
                                                        if (i != 1) {
                                                            if (i == 2) {
                                                                ol.g(str6);
                                                                ow0 ow0Var = kw0Var22.R;
                                                                if (ow0Var != null) {
                                                                    new b41(ow0Var, ow0Var.e).k(false).k(true);
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            try {
                                                                String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                                if (guessFileName == null) {
                                                                    guessFileName = "image.png";
                                                                }
                                                                DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                                request.setMimeType("image/*");
                                                                request.setDescription(of6.M0(2131742472, null));
                                                                request.setNotificationVisibility(1);
                                                                request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                                DownloadManager downloadManager = (DownloadManager) kw0Var22.getContext().getSystemService("download");
                                                                if (downloadManager != null) {
                                                                    downloadManager.enqueue(request);
                                                                }
                                                                ow0 ow0Var2 = kw0Var22.R;
                                                                if (ow0Var2 != null) {
                                                                    new b41(ow0Var2, ow0Var2.e).Q(R.raw.ic_download, 36, ol.T2(of6.a0(null, null, 2131742471, guessFileName))).k(true);
                                                                    break;
                                                                }
                                                            } catch (Exception e32) {
                                                                ue4.g(e32, true);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent.putExtra("create_new_tab", true);
                                                            intent.putExtra("com.android.browser.application_id", kw0Var22.getContext().getPackageName());
                                                            kw0Var22.getContext().startActivity(intent);
                                                            break;
                                                        } catch (Exception e42) {
                                                            ue4.g(e42, true);
                                                            kw0Var22.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    kw0 kw0Var3 = wv0Var2.a;
                                                    if (i != 0) {
                                                        if (i != 1) {
                                                            if (i == 2) {
                                                                ol.g(str6);
                                                                ow0 ow0Var3 = kw0Var3.R;
                                                                if (ow0Var3 != null) {
                                                                    new b41(ow0Var3, ow0Var3.e).k(false).k(true);
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            try {
                                                                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                                intent2.putExtra("create_new_tab", true);
                                                                intent2.putExtra("com.android.browser.application_id", kw0Var3.getContext().getPackageName());
                                                                kw0Var3.getContext().startActivity(intent2);
                                                                break;
                                                            } catch (Exception e5) {
                                                                ue4.g(e5, true);
                                                                kw0Var3.loadUrl(str6);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        kw0Var3.loadUrl(str6);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    };
                                    h2.L = charSequenceArr3;
                                    h2.K = onClickListener3;
                                    h2.show();
                                    kw0Var2.G = h2;
                                }
                            }
                            try {
                                str4 = URLDecoder.decode(str3.replaceAll("\\+", "%2b"), "UTF-8");
                            } catch (Exception e5) {
                                e = e5;
                                ue4.g(e, true);
                                str4 = str3;
                                h2.Q = true;
                                h2.O = str4;
                                h2.P = false;
                                CharSequence[] charSequenceArr32 = {of6.M0(2131747508, null), of6.M0(2131754934, null), of6.M0(2131751719, null)};
                                DialogInterface.OnClickListener onClickListener32 = new DialogInterface.OnClickListener() { // from class: vv0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        byte b6 = b4;
                                        String str6 = str5;
                                        wv0 wv0Var2 = wv0Var;
                                        switch (b6) {
                                            case 0:
                                                kw0 kw0Var22 = wv0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            ol.g(str6);
                                                            ow0 ow0Var = kw0Var22.R;
                                                            if (ow0Var != null) {
                                                                new b41(ow0Var, ow0Var.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                            if (guessFileName == null) {
                                                                guessFileName = "image.png";
                                                            }
                                                            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                            request.setMimeType("image/*");
                                                            request.setDescription(of6.M0(2131742472, null));
                                                            request.setNotificationVisibility(1);
                                                            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                            DownloadManager downloadManager = (DownloadManager) kw0Var22.getContext().getSystemService("download");
                                                            if (downloadManager != null) {
                                                                downloadManager.enqueue(request);
                                                            }
                                                            ow0 ow0Var2 = kw0Var22.R;
                                                            if (ow0Var2 != null) {
                                                                new b41(ow0Var2, ow0Var2.e).Q(R.raw.ic_download, 36, ol.T2(of6.a0(null, null, 2131742471, guessFileName))).k(true);
                                                                break;
                                                            }
                                                        } catch (Exception e32) {
                                                            ue4.g(e32, true);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent.putExtra("create_new_tab", true);
                                                        intent.putExtra("com.android.browser.application_id", kw0Var22.getContext().getPackageName());
                                                        kw0Var22.getContext().startActivity(intent);
                                                        break;
                                                    } catch (Exception e42) {
                                                        ue4.g(e42, true);
                                                        kw0Var22.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                                break;
                                            default:
                                                kw0 kw0Var3 = wv0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            ol.g(str6);
                                                            ow0 ow0Var3 = kw0Var3.R;
                                                            if (ow0Var3 != null) {
                                                                new b41(ow0Var3, ow0Var3.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent2.putExtra("create_new_tab", true);
                                                            intent2.putExtra("com.android.browser.application_id", kw0Var3.getContext().getPackageName());
                                                            kw0Var3.getContext().startActivity(intent2);
                                                            break;
                                                        } catch (Exception e52) {
                                                            ue4.g(e52, true);
                                                            kw0Var3.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    kw0Var3.loadUrl(str6);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                h2.L = charSequenceArr32;
                                h2.K = onClickListener32;
                                h2.show();
                                kw0Var2.G = h2;
                            }
                            h2.Q = true;
                            h2.O = str4;
                            h2.P = false;
                            CharSequence[] charSequenceArr322 = {of6.M0(2131747508, null), of6.M0(2131754934, null), of6.M0(2131751719, null)};
                            DialogInterface.OnClickListener onClickListener322 = new DialogInterface.OnClickListener() { // from class: vv0
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b6 = b4;
                                    String str6 = str5;
                                    wv0 wv0Var2 = wv0Var;
                                    switch (b6) {
                                        case 0:
                                            kw0 kw0Var22 = wv0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        ol.g(str6);
                                                        ow0 ow0Var = kw0Var22.R;
                                                        if (ow0Var != null) {
                                                            new b41(ow0Var, ow0Var.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                        if (guessFileName == null) {
                                                            guessFileName = "image.png";
                                                        }
                                                        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                        request.setMimeType("image/*");
                                                        request.setDescription(of6.M0(2131742472, null));
                                                        request.setNotificationVisibility(1);
                                                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                        DownloadManager downloadManager = (DownloadManager) kw0Var22.getContext().getSystemService("download");
                                                        if (downloadManager != null) {
                                                            downloadManager.enqueue(request);
                                                        }
                                                        ow0 ow0Var2 = kw0Var22.R;
                                                        if (ow0Var2 != null) {
                                                            new b41(ow0Var2, ow0Var2.e).Q(R.raw.ic_download, 36, ol.T2(of6.a0(null, null, 2131742471, guessFileName))).k(true);
                                                            break;
                                                        }
                                                    } catch (Exception e32) {
                                                        ue4.g(e32, true);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent.putExtra("create_new_tab", true);
                                                    intent.putExtra("com.android.browser.application_id", kw0Var22.getContext().getPackageName());
                                                    kw0Var22.getContext().startActivity(intent);
                                                    break;
                                                } catch (Exception e42) {
                                                    ue4.g(e42, true);
                                                    kw0Var22.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            kw0 kw0Var3 = wv0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        ol.g(str6);
                                                        ow0 ow0Var3 = kw0Var3.R;
                                                        if (ow0Var3 != null) {
                                                            new b41(ow0Var3, ow0Var3.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent2.putExtra("create_new_tab", true);
                                                        intent2.putExtra("com.android.browser.application_id", kw0Var3.getContext().getPackageName());
                                                        kw0Var3.getContext().startActivity(intent2);
                                                        break;
                                                    } catch (Exception e52) {
                                                        ue4.g(e52, true);
                                                        kw0Var3.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                kw0Var3.loadUrl(str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            h2.L = charSequenceArr322;
                            h2.K = onClickListener322;
                            h2.show();
                            kw0Var2.G = h2;
                    }
                }
            });
            return true;
        }
        if (hitTestResult.getType() != 5) {
            return false;
        }
        final String extra2 = hitTestResult.getExtra();
        ol.d3(new Runnable(this) { // from class: uv0
            public final /* synthetic */ wv0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Can't wrap try/catch for region: R(8:22|23|24|(4:28|30|31|32)|37|30|31|32) */
            /* JADX WARN: Code restructure failed: missing block: B:35:0x00ae, code lost:
            
                r4 = e;
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                String str;
                String str2;
                Uri parse;
                String str3;
                String str4;
                byte b3 = b2;
                final String str5 = extra2;
                final wv0 wv0Var = this.b;
                final byte b4 = 0;
                final byte b5 = 1;
                switch (b3) {
                    case 0:
                        kw0 kw0Var = wv0Var.a;
                        ky0 h = cn9.h(1, null, kw0Var.getContext(), false);
                        try {
                            parse = Uri.parse(str5);
                        } catch (Exception e) {
                            try {
                                ue4.g(e, false);
                            } catch (Exception e2) {
                                e = e2;
                                str = str5;
                                ue4.g(e, true);
                                str2 = str;
                                h.Q = true;
                                h.O = str2;
                                h.P = false;
                                CharSequence[] charSequenceArr22 = {of6.M0(2131747506, null), of6.M0(2131747508, null), of6.M0(2131751724, null)};
                                DialogInterface.OnClickListener onClickListener22 = new DialogInterface.OnClickListener() { // from class: vv0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        byte b6 = b5;
                                        String str6 = str5;
                                        wv0 wv0Var2 = wv0Var;
                                        switch (b6) {
                                            case 0:
                                                kw0 kw0Var22 = wv0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            ol.g(str6);
                                                            ow0 ow0Var = kw0Var22.R;
                                                            if (ow0Var != null) {
                                                                new b41(ow0Var, ow0Var.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                            if (guessFileName == null) {
                                                                guessFileName = "image.png";
                                                            }
                                                            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                            request.setMimeType("image/*");
                                                            request.setDescription(of6.M0(2131742472, null));
                                                            request.setNotificationVisibility(1);
                                                            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                            DownloadManager downloadManager = (DownloadManager) kw0Var22.getContext().getSystemService("download");
                                                            if (downloadManager != null) {
                                                                downloadManager.enqueue(request);
                                                            }
                                                            ow0 ow0Var2 = kw0Var22.R;
                                                            if (ow0Var2 != null) {
                                                                new b41(ow0Var2, ow0Var2.e).Q(R.raw.ic_download, 36, ol.T2(of6.a0(null, null, 2131742471, guessFileName))).k(true);
                                                                break;
                                                            }
                                                        } catch (Exception e32) {
                                                            ue4.g(e32, true);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent.putExtra("create_new_tab", true);
                                                        intent.putExtra("com.android.browser.application_id", kw0Var22.getContext().getPackageName());
                                                        kw0Var22.getContext().startActivity(intent);
                                                        break;
                                                    } catch (Exception e42) {
                                                        ue4.g(e42, true);
                                                        kw0Var22.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                                break;
                                            default:
                                                kw0 kw0Var3 = wv0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            ol.g(str6);
                                                            ow0 ow0Var3 = kw0Var3.R;
                                                            if (ow0Var3 != null) {
                                                                new b41(ow0Var3, ow0Var3.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent2.putExtra("create_new_tab", true);
                                                            intent2.putExtra("com.android.browser.application_id", kw0Var3.getContext().getPackageName());
                                                            kw0Var3.getContext().startActivity(intent2);
                                                            break;
                                                        } catch (Exception e52) {
                                                            ue4.g(e52, true);
                                                            kw0Var3.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    kw0Var3.loadUrl(str6);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                h.L = charSequenceArr22;
                                h.K = onClickListener22;
                                h.show();
                                kw0Var.G = h;
                                return;
                            }
                        }
                        if (parse != null && !parse.getScheme().equalsIgnoreCase("data")) {
                            str = k11.x(parse, null, null, k11.a(parse.getHost()), null);
                            str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
                            h.Q = true;
                            h.O = str2;
                            h.P = false;
                            CharSequence[] charSequenceArr222 = {of6.M0(2131747506, null), of6.M0(2131747508, null), of6.M0(2131751724, null)};
                            DialogInterface.OnClickListener onClickListener222 = new DialogInterface.OnClickListener() { // from class: vv0
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b6 = b5;
                                    String str6 = str5;
                                    wv0 wv0Var2 = wv0Var;
                                    switch (b6) {
                                        case 0:
                                            kw0 kw0Var22 = wv0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        ol.g(str6);
                                                        ow0 ow0Var = kw0Var22.R;
                                                        if (ow0Var != null) {
                                                            new b41(ow0Var, ow0Var.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                        if (guessFileName == null) {
                                                            guessFileName = "image.png";
                                                        }
                                                        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                        request.setMimeType("image/*");
                                                        request.setDescription(of6.M0(2131742472, null));
                                                        request.setNotificationVisibility(1);
                                                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                        DownloadManager downloadManager = (DownloadManager) kw0Var22.getContext().getSystemService("download");
                                                        if (downloadManager != null) {
                                                            downloadManager.enqueue(request);
                                                        }
                                                        ow0 ow0Var2 = kw0Var22.R;
                                                        if (ow0Var2 != null) {
                                                            new b41(ow0Var2, ow0Var2.e).Q(R.raw.ic_download, 36, ol.T2(of6.a0(null, null, 2131742471, guessFileName))).k(true);
                                                            break;
                                                        }
                                                    } catch (Exception e32) {
                                                        ue4.g(e32, true);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent.putExtra("create_new_tab", true);
                                                    intent.putExtra("com.android.browser.application_id", kw0Var22.getContext().getPackageName());
                                                    kw0Var22.getContext().startActivity(intent);
                                                    break;
                                                } catch (Exception e42) {
                                                    ue4.g(e42, true);
                                                    kw0Var22.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            kw0 kw0Var3 = wv0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        ol.g(str6);
                                                        ow0 ow0Var3 = kw0Var3.R;
                                                        if (ow0Var3 != null) {
                                                            new b41(ow0Var3, ow0Var3.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent2.putExtra("create_new_tab", true);
                                                        intent2.putExtra("com.android.browser.application_id", kw0Var3.getContext().getPackageName());
                                                        kw0Var3.getContext().startActivity(intent2);
                                                        break;
                                                    } catch (Exception e52) {
                                                        ue4.g(e52, true);
                                                        kw0Var3.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                kw0Var3.loadUrl(str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            h.L = charSequenceArr222;
                            h.K = onClickListener222;
                            h.show();
                            kw0Var.G = h;
                        }
                        str = str5;
                        str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
                        h.Q = true;
                        h.O = str2;
                        h.P = false;
                        CharSequence[] charSequenceArr2222 = {of6.M0(2131747506, null), of6.M0(2131747508, null), of6.M0(2131751724, null)};
                        DialogInterface.OnClickListener onClickListener2222 = new DialogInterface.OnClickListener() { // from class: vv0
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) {
                                byte b6 = b5;
                                String str6 = str5;
                                wv0 wv0Var2 = wv0Var;
                                switch (b6) {
                                    case 0:
                                        kw0 kw0Var22 = wv0Var2.a;
                                        if (i != 0) {
                                            if (i != 1) {
                                                if (i == 2) {
                                                    ol.g(str6);
                                                    ow0 ow0Var = kw0Var22.R;
                                                    if (ow0Var != null) {
                                                        new b41(ow0Var, ow0Var.e).k(false).k(true);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                    if (guessFileName == null) {
                                                        guessFileName = "image.png";
                                                    }
                                                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                    request.setMimeType("image/*");
                                                    request.setDescription(of6.M0(2131742472, null));
                                                    request.setNotificationVisibility(1);
                                                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                    DownloadManager downloadManager = (DownloadManager) kw0Var22.getContext().getSystemService("download");
                                                    if (downloadManager != null) {
                                                        downloadManager.enqueue(request);
                                                    }
                                                    ow0 ow0Var2 = kw0Var22.R;
                                                    if (ow0Var2 != null) {
                                                        new b41(ow0Var2, ow0Var2.e).Q(R.raw.ic_download, 36, ol.T2(of6.a0(null, null, 2131742471, guessFileName))).k(true);
                                                        break;
                                                    }
                                                } catch (Exception e32) {
                                                    ue4.g(e32, true);
                                                    return;
                                                }
                                            }
                                        } else {
                                            try {
                                                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                intent.putExtra("create_new_tab", true);
                                                intent.putExtra("com.android.browser.application_id", kw0Var22.getContext().getPackageName());
                                                kw0Var22.getContext().startActivity(intent);
                                                break;
                                            } catch (Exception e42) {
                                                ue4.g(e42, true);
                                                kw0Var22.loadUrl(str6);
                                                return;
                                            }
                                        }
                                        break;
                                    default:
                                        kw0 kw0Var3 = wv0Var2.a;
                                        if (i != 0) {
                                            if (i != 1) {
                                                if (i == 2) {
                                                    ol.g(str6);
                                                    ow0 ow0Var3 = kw0Var3.R;
                                                    if (ow0Var3 != null) {
                                                        new b41(ow0Var3, ow0Var3.e).k(false).k(true);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent2.putExtra("create_new_tab", true);
                                                    intent2.putExtra("com.android.browser.application_id", kw0Var3.getContext().getPackageName());
                                                    kw0Var3.getContext().startActivity(intent2);
                                                    break;
                                                } catch (Exception e52) {
                                                    ue4.g(e52, true);
                                                    kw0Var3.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                        } else {
                                            kw0Var3.loadUrl(str6);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        h.L = charSequenceArr2222;
                        h.K = onClickListener2222;
                        h.show();
                        kw0Var.G = h;
                        break;
                    default:
                        kw0 kw0Var2 = wv0Var.a;
                        ky0 h2 = cn9.h(1, null, kw0Var2.getContext(), false);
                        try {
                            Uri parse2 = Uri.parse(str5);
                            str3 = k11.x(parse2, null, null, k11.a(parse2.getHost()), null);
                        } catch (Exception e3) {
                            try {
                                ue4.g(e3, false);
                                str3 = str5;
                            } catch (Exception e4) {
                                e = e4;
                                str3 = str5;
                                ue4.g(e, true);
                                str4 = str3;
                                h2.Q = true;
                                h2.O = str4;
                                h2.P = false;
                                CharSequence[] charSequenceArr322 = {of6.M0(2131747508, null), of6.M0(2131754934, null), of6.M0(2131751719, null)};
                                DialogInterface.OnClickListener onClickListener322 = new DialogInterface.OnClickListener() { // from class: vv0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        byte b6 = b4;
                                        String str6 = str5;
                                        wv0 wv0Var2 = wv0Var;
                                        switch (b6) {
                                            case 0:
                                                kw0 kw0Var22 = wv0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            ol.g(str6);
                                                            ow0 ow0Var = kw0Var22.R;
                                                            if (ow0Var != null) {
                                                                new b41(ow0Var, ow0Var.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                            if (guessFileName == null) {
                                                                guessFileName = "image.png";
                                                            }
                                                            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                            request.setMimeType("image/*");
                                                            request.setDescription(of6.M0(2131742472, null));
                                                            request.setNotificationVisibility(1);
                                                            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                            DownloadManager downloadManager = (DownloadManager) kw0Var22.getContext().getSystemService("download");
                                                            if (downloadManager != null) {
                                                                downloadManager.enqueue(request);
                                                            }
                                                            ow0 ow0Var2 = kw0Var22.R;
                                                            if (ow0Var2 != null) {
                                                                new b41(ow0Var2, ow0Var2.e).Q(R.raw.ic_download, 36, ol.T2(of6.a0(null, null, 2131742471, guessFileName))).k(true);
                                                                break;
                                                            }
                                                        } catch (Exception e32) {
                                                            ue4.g(e32, true);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent.putExtra("create_new_tab", true);
                                                        intent.putExtra("com.android.browser.application_id", kw0Var22.getContext().getPackageName());
                                                        kw0Var22.getContext().startActivity(intent);
                                                        break;
                                                    } catch (Exception e42) {
                                                        ue4.g(e42, true);
                                                        kw0Var22.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                                break;
                                            default:
                                                kw0 kw0Var3 = wv0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            ol.g(str6);
                                                            ow0 ow0Var3 = kw0Var3.R;
                                                            if (ow0Var3 != null) {
                                                                new b41(ow0Var3, ow0Var3.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent2.putExtra("create_new_tab", true);
                                                            intent2.putExtra("com.android.browser.application_id", kw0Var3.getContext().getPackageName());
                                                            kw0Var3.getContext().startActivity(intent2);
                                                            break;
                                                        } catch (Exception e52) {
                                                            ue4.g(e52, true);
                                                            kw0Var3.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    kw0Var3.loadUrl(str6);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                h2.L = charSequenceArr322;
                                h2.K = onClickListener322;
                                h2.show();
                                kw0Var2.G = h2;
                            }
                        }
                        try {
                            str4 = URLDecoder.decode(str3.replaceAll("\\+", "%2b"), "UTF-8");
                        } catch (Exception e5) {
                            e = e5;
                            ue4.g(e, true);
                            str4 = str3;
                            h2.Q = true;
                            h2.O = str4;
                            h2.P = false;
                            CharSequence[] charSequenceArr3222 = {of6.M0(2131747508, null), of6.M0(2131754934, null), of6.M0(2131751719, null)};
                            DialogInterface.OnClickListener onClickListener3222 = new DialogInterface.OnClickListener() { // from class: vv0
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b6 = b4;
                                    String str6 = str5;
                                    wv0 wv0Var2 = wv0Var;
                                    switch (b6) {
                                        case 0:
                                            kw0 kw0Var22 = wv0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        ol.g(str6);
                                                        ow0 ow0Var = kw0Var22.R;
                                                        if (ow0Var != null) {
                                                            new b41(ow0Var, ow0Var.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                        if (guessFileName == null) {
                                                            guessFileName = "image.png";
                                                        }
                                                        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                        request.setMimeType("image/*");
                                                        request.setDescription(of6.M0(2131742472, null));
                                                        request.setNotificationVisibility(1);
                                                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                        DownloadManager downloadManager = (DownloadManager) kw0Var22.getContext().getSystemService("download");
                                                        if (downloadManager != null) {
                                                            downloadManager.enqueue(request);
                                                        }
                                                        ow0 ow0Var2 = kw0Var22.R;
                                                        if (ow0Var2 != null) {
                                                            new b41(ow0Var2, ow0Var2.e).Q(R.raw.ic_download, 36, ol.T2(of6.a0(null, null, 2131742471, guessFileName))).k(true);
                                                            break;
                                                        }
                                                    } catch (Exception e32) {
                                                        ue4.g(e32, true);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent.putExtra("create_new_tab", true);
                                                    intent.putExtra("com.android.browser.application_id", kw0Var22.getContext().getPackageName());
                                                    kw0Var22.getContext().startActivity(intent);
                                                    break;
                                                } catch (Exception e42) {
                                                    ue4.g(e42, true);
                                                    kw0Var22.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            kw0 kw0Var3 = wv0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        ol.g(str6);
                                                        ow0 ow0Var3 = kw0Var3.R;
                                                        if (ow0Var3 != null) {
                                                            new b41(ow0Var3, ow0Var3.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent2.putExtra("create_new_tab", true);
                                                        intent2.putExtra("com.android.browser.application_id", kw0Var3.getContext().getPackageName());
                                                        kw0Var3.getContext().startActivity(intent2);
                                                        break;
                                                    } catch (Exception e52) {
                                                        ue4.g(e52, true);
                                                        kw0Var3.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                kw0Var3.loadUrl(str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            h2.L = charSequenceArr3222;
                            h2.K = onClickListener3222;
                            h2.show();
                            kw0Var2.G = h2;
                        }
                        h2.Q = true;
                        h2.O = str4;
                        h2.P = false;
                        CharSequence[] charSequenceArr32222 = {of6.M0(2131747508, null), of6.M0(2131754934, null), of6.M0(2131751719, null)};
                        DialogInterface.OnClickListener onClickListener32222 = new DialogInterface.OnClickListener() { // from class: vv0
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) {
                                byte b6 = b4;
                                String str6 = str5;
                                wv0 wv0Var2 = wv0Var;
                                switch (b6) {
                                    case 0:
                                        kw0 kw0Var22 = wv0Var2.a;
                                        if (i != 0) {
                                            if (i != 1) {
                                                if (i == 2) {
                                                    ol.g(str6);
                                                    ow0 ow0Var = kw0Var22.R;
                                                    if (ow0Var != null) {
                                                        new b41(ow0Var, ow0Var.e).k(false).k(true);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                    if (guessFileName == null) {
                                                        guessFileName = "image.png";
                                                    }
                                                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                    request.setMimeType("image/*");
                                                    request.setDescription(of6.M0(2131742472, null));
                                                    request.setNotificationVisibility(1);
                                                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                    DownloadManager downloadManager = (DownloadManager) kw0Var22.getContext().getSystemService("download");
                                                    if (downloadManager != null) {
                                                        downloadManager.enqueue(request);
                                                    }
                                                    ow0 ow0Var2 = kw0Var22.R;
                                                    if (ow0Var2 != null) {
                                                        new b41(ow0Var2, ow0Var2.e).Q(R.raw.ic_download, 36, ol.T2(of6.a0(null, null, 2131742471, guessFileName))).k(true);
                                                        break;
                                                    }
                                                } catch (Exception e32) {
                                                    ue4.g(e32, true);
                                                    return;
                                                }
                                            }
                                        } else {
                                            try {
                                                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                intent.putExtra("create_new_tab", true);
                                                intent.putExtra("com.android.browser.application_id", kw0Var22.getContext().getPackageName());
                                                kw0Var22.getContext().startActivity(intent);
                                                break;
                                            } catch (Exception e42) {
                                                ue4.g(e42, true);
                                                kw0Var22.loadUrl(str6);
                                                return;
                                            }
                                        }
                                        break;
                                    default:
                                        kw0 kw0Var3 = wv0Var2.a;
                                        if (i != 0) {
                                            if (i != 1) {
                                                if (i == 2) {
                                                    ol.g(str6);
                                                    ow0 ow0Var3 = kw0Var3.R;
                                                    if (ow0Var3 != null) {
                                                        new b41(ow0Var3, ow0Var3.e).k(false).k(true);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent2.putExtra("create_new_tab", true);
                                                    intent2.putExtra("com.android.browser.application_id", kw0Var3.getContext().getPackageName());
                                                    kw0Var3.getContext().startActivity(intent2);
                                                    break;
                                                } catch (Exception e52) {
                                                    ue4.g(e52, true);
                                                    kw0Var3.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                        } else {
                                            kw0Var3.loadUrl(str6);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        h2.L = charSequenceArr32222;
                        h2.K = onClickListener32222;
                        h2.show();
                        kw0Var2.G = h2;
                }
            }
        });
        return true;
    }
}
